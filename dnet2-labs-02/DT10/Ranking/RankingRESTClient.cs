using Ranking;
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json;
using System.Text.Json.Serialization;

namespace RestClient
{
    class Program
    {
        public static IEnumerable<Competitor> GetTest(string url)
        {
            var httpClientHandler = new HttpClientHandler();
            httpClientHandler.ServerCertificateCustomValidationCallback = (message, cert, chain, errors) => { return true; };
            using (var httpClient = new HttpClient(httpClientHandler))
            {
                var response = httpClient.GetStringAsync(new Uri(url)).Result;
                var rankingList = JsonSerializer.Deserialize<IEnumerable<Competitor>>(response, new JsonSerializerOptions { PropertyNamingPolicy = JsonNamingPolicy.CamelCase });
                return rankingList;
            }
        }
        static void Main(string[] args)
        {
            IEnumerable<Competitor> rList = GetTest("http://localhost:61558/Ranking");
            foreach (var c in rList)
            {
                Console.WriteLine(c.Name + " - " + c.Time);
            }
            Console.ReadKey();
        }
    }
}