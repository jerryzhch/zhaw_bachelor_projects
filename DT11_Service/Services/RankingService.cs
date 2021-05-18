using Google.Protobuf.WellKnownTypes;
using Grpc.Core;
using Microsoft.Extensions.Logging;
using System.Collections.Generic;
using System.Threading.Tasks;

namespace DT11_Service.Services
{
    public class RankingService : Ranking.RankingBase
    {
        private readonly ILogger<RankingService> _logger;
        public RankingService(ILogger<RankingService> logger)
        {
            _logger = logger;
        }

        public override Task<RankingList> AllRankings(Empty request, ServerCallContext context)
        {
            RankingList rankingList = new RankingList();
            rankingList.Items.AddRange(GetRankingList());

            return Task.FromResult<RankingList>(rankingList);
        }

        public List<Competitor> GetRankingList()
        {
            string[] ranks = {"Mueller Stefan,02:31:14","Marti Adrian,2:30:09",
                                "Kiptum Daniel,2:11:31", "Ancay Tarcis,2:20:02",
                                "Kreibuhl Christian,2:21:47", "Ott Michael,2:33:48",
                                "Menzi Christoph,2:27:26", "Oliver Ruben,2:32:12",
                                "Elmer Beat,2:33:53", "Kuehni Martin,2:33:36"};
            List<Competitor> ranklingList = new List<Competitor>();
            foreach (string r in ranks)
            {
                Competitor c = new Competitor()
                {
                    Name = r.Split(',')[0],
                    Time = r.Split(',')[1]
                };
                ranklingList.Add(c);
            };
            return ranklingList;
        }
    }
}
