//
//  DetailView.swift
//  P12_iTunes
//
//  Created by admin on 10.05.22.
//

import SwiftUI

struct TracksWrapper : Decodable {
    var results : [Tracks]
}

struct Tracks : Decodable, Identifiable {
    var trackName : String?
    var trackId : Int?
    var releaseDate : Date?
    var artworkUrl100: URL?
    var trackTimeMillis: Double?
    var collectionId: Int
    var collectionName: String?
    var id : Int {
        get {
            if (trackId != nil) {
                return trackId!
            }else {
                return collectionId
            }
        }
    }
}

struct DetailView: View {
    var collectionId : Int
    @State var tracks : TracksWrapper = TracksWrapper(results: [Tracks]())
    var body: some View {
        VStack(alignment: .center) {
            let title = tracks.results.first(where: {$0.collectionName != nil})
            if (title != nil) {
                Text(title!.collectionName!).font(.headline)
            }
            let date = tracks.results.first(where: {$0.releaseDate != nil})
            if (date != nil) {
                Text(getYear(date: title!.releaseDate!))
            }
            let image = tracks.results.first(where: {$0.artworkUrl100 != nil})
            if (image != nil) {
                AsyncImage(url: image!.artworkUrl100!,
                           content: { image in
                               image.resizable()
                                    .aspectRatio(contentMode: .fit)
                                    .frame(maxWidth: 100, maxHeight: 100)
                           },
                           placeholder: {
                               ProgressView()
                           }
                           )
            }
            VStack(alignment: .leading) {
                List {
                ForEach(Array(zip(tracks.results.indices, tracks.results)), id: \.0) { index, entry in
                    if(entry.trackName != nil && entry.trackTimeMillis != nil) {
                        HStack {
                            Text(String(index)).frame(alignment: .trailing)
                            Text(String(entry.trackName!)).frame(maxWidth: .infinity, alignment: .leading)
                            Spacer()
                            Text(getTime(time: entry.trackTimeMillis!))
                        }
                    }
                }
                }.listStyle(PlainListStyle())
            }.padding()
            Spacer()
        }.onAppear(perform: {
            Task {
                await tracks = loadJson()
            }
        })
    }
    
    
    
    func loadJson() async -> TracksWrapper {
      do {
          let data = try await fromUrl()
          let decoder = JSONDecoder()
          decoder.dateDecodingStrategy = .iso8601
          return try decoder.decode(TracksWrapper.self, from: data)
      } catch {
        fatalError("Couldn't load file from main bundle:\n\(error)")
      }
    }

    func fromUrl() async throws -> Data {
        let apiUrl = "https://itunes.apple.com/lookup?id="+String(collectionId)+"&entity=song"
        let encodedUrl = apiUrl.addingPercentEncoding(withAllowedCharacters: .urlQueryAllowed) ?? ""
        let url = URL(string: encodedUrl)
        let urlRequest = URLRequest(url: url!)
        let(data, response) = try await URLSession.shared.data(for: urlRequest)
        return data
        
    }
    
    func getYear(date: Date) -> String {
        let dateFormatter = DateFormatter()
        dateFormatter.dateFormat = "YYYY"
        let year = dateFormatter.string(from: date)
        return year
    }
    
    func getTime(time: Double) -> String {
        let minutes = Int((time/60).truncatingRemainder(dividingBy: 60))
        let seconds = Int(time.truncatingRemainder(dividingBy: 60))
        return String(format: "%02d:%02d", minutes, seconds)
    }
}
