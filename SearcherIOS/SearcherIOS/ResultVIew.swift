//
//  ResultView.swift
//  SearcherIOS
//
//  Created by admin on 14.05.22.
//

import SwiftUI

struct AuthorEntry: Decodable, Identifiable {
    var totalCount : Int?
    var results : [AuthorDetail] = []
    var id: Int {
        get {
            return 0
        }
    }
}
struct AuthorDetail: Decodable, Identifiable {
    var author : String?
    var content : String?
    var id: Int {
        get {
            return 0
        }
    }
}

struct ImageEntry: Codable {
    var total : Int?
    var results : [ImageResult]
}

struct ImageResult : Codable {
    var id : String
    var description : String?
    var urls : URLS
    
}
struct URLS : Codable {
    var full : String
}
struct ResultView: View {
    @State var authorContent = AuthorEntry()
    @State var imageContent = [ImageResult] ()
    let token = "REDACTED_API_KEY"
    var searchQuery : String
    var body: some View {
        VStack {
            Text("Results for \(searchQuery)").lineLimit(1).font(.system(size: 25, weight: .bold, design: .serif))
            List {
                if (imageContent.count == 0 || authorContent.results.count == 0) {
                    Text("No entries found")
                }
                if (imageContent.count < authorContent.results.count){
                    ForEach(self.imageContent.indices, id: \.self) { index in
                        NavigationLink(destination: DetailView(quote: self.authorContent.results[index], image: self.imageContent[index].urls.full)) {
                                Text(self.authorContent.results[index].author ?? "No Author").font(.system(size: 10)).frame(maxWidth: .infinity, alignment: .leading)
                                Text("Result \(index+1)").frame(maxWidth: .infinity, alignment: .leading)
                        }
                    }
                } else {
                    ForEach(self.authorContent.results.indices, id: \.self) { index in
                        NavigationLink(destination: DetailView(quote: self.authorContent.results[index], image: self.imageContent[index].urls.full)) {
                                Text(self.authorContent.results[index].author ?? "No Author").frame(maxWidth: .infinity, alignment: .leading)
                                Text("Result \(index+1)").font(.system(size: 10)).frame(maxWidth: .infinity, alignment: .leading)
                        }
                    }
                }
            }.listStyle(PlainListStyle())
            .onAppear(perform: {
                Task {
                    await authorContent = loadJsonQuotes()
                    await loadJsonImages()
                }
            })
        }
        
    }
    func loadJsonQuotes() async -> AuthorEntry {
      do {
          let data = try await fromQuotesApi()
          let decoder = JSONDecoder()
          let decodedData = try decoder.decode(AuthorEntry.self, from: data)
          return decodedData
      } catch {
        fatalError("Couldn't load file from main bundle:\n\(error)")
      }
    }
    func loadJsonImages() async {
        let apiUrl = "https://api.unsplash.com/search/photos?query="+searchQuery
        let encodedUrl = apiUrl.addingPercentEncoding(withAllowedCharacters: .urlQueryAllowed) ?? ""
        let url = URL(string: encodedUrl)
        var urlRequest = URLRequest(url: url!)
        urlRequest.httpMethod = "GET"
        urlRequest.setValue("Client-ID \(token)", forHTTPHeaderField: "Authorization")
        let task = URLSession.shared.dataTask(with: urlRequest) { (data, response, error) in
            guard let data = data else { return }
            do {
                let res = try JSONDecoder().decode(ImageEntry.self, from: data)
                self.imageContent.append(contentsOf: res.results)
            } catch {
            fatalError("Couldn't load file from main bundle:\n\(error)")
          }
        }
        task.resume()
    }

    func fromQuotesApi() async throws -> Data {
        let apiUrl = "https://api.quotable.io/search/quotes?query="+searchQuery
        let encodedUrl = apiUrl.addingPercentEncoding(withAllowedCharacters: .urlQueryAllowed) ?? ""
        let url = URL(string: encodedUrl)
        let urlRequest = URLRequest(url: url!)
        let(data, response) = try await URLSession.shared.data(for: urlRequest)
        return data
        
    }
        
}
