//
//  ContentView.swift
//  Shared
//
//  Created by admin on 10.05.22.
//

import SwiftUI

struct SongWrapper : Decodable {
    var results : [SongEntry]
}

struct SongEntry : Decodable, Identifiable {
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
    @State var searchQuery : String = "Muse"
    @State var songs = [SongEntry] ()
    
    var body: some View {
        NavigationView {
            VStack {
                TextField("Search", text: $searchQuery, onEditingChanged: {t in},
                    onCommit: {
                        Task {
                            await songs = loadJson()
                        }
                    })
                    .textFieldStyle(RoundedBorderTextFieldStyle())
                    .padding().accessibility(hint: Text("Rolling Stones"))
                List(songs) { entry in
                    NavigationLink(destination: DetailView(collectionId: entry.collectionId ?? 0)) {
                        VStack {
                            Text(entry.collectionName ?? "").frame(maxWidth: .infinity, alignment: .leading)
                            Text(entry.artistName ?? "Joe mama").font(.system(size: 10)).frame(maxWidth: .infinity, alignment: .leading)
                        }
                    }
                }.listStyle(PlainListStyle()).onAppear(perform: {
                    Task {
                        await songs = loadJson()
                    }
                })
            }.navigationTitle("Collections")
        }
    }
    
    
    func loadJson() async -> [SongEntry] {
      do {
        let data = try await fromUrl()
        let decoder = JSONDecoder()

        let decodedData = try decoder.decode(SongWrapper.self, from: data)
          return decodedData.results.filter({ return $0.collectionType != nil})
      } catch {
        fatalError("Couldn't load file from main bundle:\n\(error)")
      }
    }

    func fromUrl() async throws -> Data {
        let apiUrl = "https://itunes.apple.com/search?term="+searchQuery+"&entity=album"
        let encodedUrl = apiUrl.addingPercentEncoding(withAllowedCharacters: .urlQueryAllowed) ?? ""
        let url = URL(string: encodedUrl)
        let urlRequest = URLRequest(url: url!)
        let(data, response) = try await URLSession.shared.data(for: urlRequest)
        return data
        
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
