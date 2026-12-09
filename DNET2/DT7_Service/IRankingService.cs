using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.ServiceModel;

namespace DT7_Service
{
    [ServiceContract]
    interface IRankingService
    {
        [OperationContract]
        List<Competitor> RankingList();
    }
}
