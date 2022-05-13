//
//  ContentView.swift
//  Shared
//
//  Created by admin on 13.05.22.
//

import SwiftUI

struct SongWrapper: Decodable {
  var results: [SongEntry]		
}

struct SongEntry: Decodable, Identifiable {
    var artistName : String?
   var collectionName : String?
   var collectionId : Int?
   var collectionType : String?
   var artworkUrl60: String?
   var artworkUrl100 : String?
   var id: Int {
       get {
           return collectionId ?? 0
       }
   }
}

struct ContentView: View {

  @State var songs = [SongEntry] ()

    var body: some View {
      List(songs) { entry in
          VStack {
              Text(entry.collectionName!).frame(maxWidth: .infinity, alignment: .leading)
              Text(entry.artistName!).frame(maxWidth: .infinity, alignment: .leading)
          }
      }.listStyle(PlainListStyle()).onAppear(perform: {
        songs = loadJson()
      })
        Text("Hello, world!")
            .padding()
    }

    func loadJson() -> [SongEntry] {
      do {
        let file = Bundle.main.url(forResource: "itunes", withExtension: "json")

        let data = try Data(contentsOf: file!)
        let decoder = JSONDecoder()

        let decodedData = try decoder.decode(SongWrapper.self, from: data)
          return decodedData.results.filter({ return $0.collectionType != nil})
      } catch {
        fatalError("Couldn't load file from main bundle:\n\(error)")
      }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
