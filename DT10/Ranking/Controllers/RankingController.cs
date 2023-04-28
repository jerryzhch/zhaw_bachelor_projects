using Microsoft.AspNetCore.Mvc;
using Microsoft.Extensions.Logging;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;

namespace Ranking.Controllers
{
    [ApiController]
    [Route("[controller]")]
    public class RankingController : ControllerBase
    {

        private readonly ILogger<RankingController> _logger;
        private readonly RankingService _rankingService;

        public RankingController(ILogger<RankingController> logger, RankingService rankingService)
        {
            _logger = logger;
            _rankingService = rankingService;
        }

        [HttpGet]
        public IEnumerable<Competitor> Get()
        {
            return _rankingService.RankingList();
        }
    }
}