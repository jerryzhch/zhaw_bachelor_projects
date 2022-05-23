//
//  ContentView.swift
//  Calculator
//
//  Created by Jeremiah Agboola on 27.04.22.
//

import SwiftUI

struct ContentView: View {
    
    @State var number1: String = ""
    @State var number2: String = ""
    @State var calcOperator: String = "+"
    @State var result: String = ""
    
    var body: some View {
        VStack {
            Text("Calculator")
                .padding()
            TextField("Number1", text: $number1,
                      onEditingChanged: {t in },
                      onCommit: { self.result = calcResult() })
                .textFieldStyle(RoundedBorderTextFieldStyle())
                .padding()
                .keyboardType(UIKeyboardType.decimalPad)
            
            HStack {
                Button(action: {
                    self.calcOperator = "+"
                }) {
                    Text("+").padding()
                }
                Button(action: {
                    self.calcOperator = "-"
                }) {
                    Text("-").padding()
                }
                Button(action: {
                    self.calcOperator = "*"
                }) {
                    Text("*").padding()
                }
                Button(action: {
                    self.calcOperator = "/"
                }) {
                    Text("/").padding()
                }
            }
                
            TextField("Number2", text: $number2,
                      onEditingChanged: {t in },
                      onCommit: { self.result = calcResult() })
                .textFieldStyle(RoundedBorderTextFieldStyle())
                .padding()
                .keyboardType(UIKeyboardType.decimalPad)
            
            Text(self.result)
        }
    }
    
    func calcResult() -> String {
        if(self.number1 != "" && self.number2 != "") {
            let n1: Int = Int(self.number1)!
            let n2: Int = Int(self.number2)!
            
            switch self.calcOperator {
            case "-":
                return String(n1 - n2)
            case "*":
                return String(n1 * n2)
            case "/":
                if (n2 == 0) {return "Division by zero"}
                return String(n1 / n2)
            default:
                return String(n1 + n2)
            }
        }
        return self.number1 + " " + self.calcOperator + " " + self.number2
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
