using ServiceReference1;
// Instantiate the Service wrapper specifying the binding and optionally the Endpoint URL. The BasicHttpBinding could be used instead.
var client = new LibraryServiceClient(LibraryServiceClient.EndpointConfiguration.WSHttpBinding_ILibraryService);
var book = await client.SearchBookAsync("Name 1");
Console.WriteLine(book.ID + " " + book.Name);
var books = client.AllBooks();
foreach (Book b in books) {
    Console.WriteLine(b.Name);
}

