//
//  DetailView.swift
//  SearcherIOS
//
//  Created by admin on 15.05.22.
//

import SwiftUI

struct DetailView: View {
    @State var quote : AuthorDetail
    @State var image : String
    var body: some View {
        VStack{
            Text("Quote by \(quote.author!)").font(.system(size: 25, weight: .bold, design: .serif))
            AsyncImage(url: URL(string: image),
                       content: { image in
                           image.resizable()
                                .aspectRatio(contentMode: .fit)
                                .frame(maxWidth: 300, maxHeight: 300)
                       },
                       placeholder: {
                           ProgressView()
                       }
                       )
            Text(quote.content!)
            Spacer()
        }
        
    }
}
