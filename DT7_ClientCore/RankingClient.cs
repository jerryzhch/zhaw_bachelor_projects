using DT7_Service;
using System;
using System.Collections.Generic;
using System.Threading.Tasks;

namespace DT7_ClientCore
{
    class RankingClient
    {
        static void Main(string[] args)
        {
            RankingServiceClient client = new RankingServiceClient();
            Task<List<Competitor>> rankingListTask = client.RankingListAsync();
            List<Competitor> rankingList = rankingListTask.Result;
            rankingList.ForEach(r => Console.WriteLine($"Name: {r.Name}\nTime: {r.Time}\n"));
            Console.ReadLine();
        }
    }
}
