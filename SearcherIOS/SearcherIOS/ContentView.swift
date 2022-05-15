//
//  ContentView.swift
//  SearcherIOS
//
//  Created by admin on 14.05.22.
//

import SwiftUI

struct ContentView: View {
    @State var searchQuery : String = ""
    var body: some View {
        NavigationView {
            VStack {
                TextField("Search", text: $searchQuery, onEditingChanged: {t in}, onCommit:{
                })
                    .textFieldStyle(RoundedBorderTextFieldStyle())
                    .padding()
                NavigationLink(destination: ResultView(searchQuery: searchQuery)){
                    Text("Start Search")
                }
            }.navigationTitle("Searcher")
        }
    }
    
    
}


struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}

