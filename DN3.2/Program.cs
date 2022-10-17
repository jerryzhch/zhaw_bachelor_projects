using System;
using System.Collections.Generic;
using System.Numerics;
using System.Text;

namespace DN3
{
    public class Space
    {

        private const double EARTH_RADIUS = 6_370.0;
        private static readonly double m_distanceEarthSun = 149.6 * Math.Pow(10, 6);
        private static readonly double m_distanceSunCenter = 25_000 * 9.46 * Math.Pow(10, 12);
        static void Main(string[] args)
        {
            Vector omegaEarth, omegaSun, omegaGalaxy;
            Vector rEarth, rSun, rGalaxy;

            InitOmegaVectors(out omegaEarth, out omegaSun, out omegaGalaxy);
            InitRVectors(out rEarth, out rSun, out rGalaxy);
            double speed = CalcSpeed(omegaEarth, omegaSun, omegaGalaxy, rEarth, rSun, rGalaxy);
            Console.WriteLine("Speed is " + speed + " km/s");
            Console.ReadLine();
        }

        public static void InitOmegaVectors(out Vector omegaEarth, out Vector omegaSun, out Vector omegaGalaxy)
        {
            Vector unitVector = new Vector(0, 1, 0);
            omegaEarth = (2 * Math.PI / (1.0 * 24 * 60 * 60)) * unitVector;
            omegaSun = (2 * Math.PI / (365.25 * 24 * 60 * 60)) * unitVector;
            omegaGalaxy = (2 * Math.PI / (((225 * Math.Pow(10, 6))) * 365.25 * 24 * 60 * 60)) * unitVector;
        }

        public static void InitRVectors(out Vector rEarth, out Vector rSun, out Vector rGalaxy)
        {
            Vector unitVector = new Vector(1, 0, 0);
            rEarth = EARTH_RADIUS * unitVector;
            rSun = m_distanceEarthSun * unitVector;
            rGalaxy = m_distanceSunCenter * unitVector;
            // TODO Implement     
        }

        public static double CalcSpeed(Vector omegaEarth, Vector omegaSun, Vector omegaGalaxy, Vector rEarth, Vector rSun, Vector rGalaxy)
        {

            return (double)(omegaEarth * rEarth + omegaSun * rSun + omegaGalaxy * rGalaxy);
        }
    }
}