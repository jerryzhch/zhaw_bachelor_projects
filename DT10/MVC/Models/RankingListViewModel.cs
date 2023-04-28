using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json;

namespace MVC.Models
{
    public class Competitor
    {
        public string Name { get; set; }
        public string Time { get; set; }
    }
    public class RankingListViewModel
    {
        public IEnumerable<Competitor> GetTest(string url)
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
    }
}