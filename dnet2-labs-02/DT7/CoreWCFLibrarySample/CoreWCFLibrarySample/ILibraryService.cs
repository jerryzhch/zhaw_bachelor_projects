using CoreWCF;

namespace LibraryServiceSolution {
    [ServiceContract]
    interface ILibraryService {
        [OperationContract]
        Book? SearchBook(string bookName);
        [OperationContract]
        IList<Book> AllBooks();
    }
}
