using Google.Protobuf.WellKnownTypes;
using Grpc.Net.Client;
using System;
using System.Threading;
using System.Threading.Tasks;

namespace DT11_Client
{
    class RankingGRPCClient
    {
        static async Task Main(string[] args)
        {
            var channel = GrpcChannel.ForAddress("https://localhost:5001");
            var client = new Ranking.RankingClient(channel);
            var reply = await client.AllRankingsAsync(new Empty());

            foreach (Competitor c in reply.Items)
            {
                Console.WriteLine($"Name: {c.Name}\t\tZeit: {c.Time}");
            }
            Console.ReadKey();
        }
    }
}
