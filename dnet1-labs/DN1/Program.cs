using System;
using System.Collections.Generic;
using System.Text;
using System.Linq;
using System.Drawing;

/// <summary>
/// Sieb des Eratosthenes
/// Autor: Karl Rege (gelöst von agboojer)
/// </summary>

namespace DN1
{
    public enum PrimeType { Prime, NotPrime };

    public class Eratosthenes
    {

        public PrimeType[] Sieve(int maxPrime)
        {
            PrimeType[] primes = new PrimeType[maxPrime];
            primes[0] = PrimeType.NotPrime;
            primes[1] = PrimeType.NotPrime;

            for (int i = 2; i * i < maxPrime; i++)
            {
                if (primes[i] == PrimeType.Prime)
                {
                    for (int j = i * i; j < maxPrime; j += i)
                    {
                        primes[j] = PrimeType.NotPrime;
                    }
                }
            }
            return primes;
        }

        public int[] PrimesAsArray(PrimeType[] primes)
        {
            var primeArray = new int[primes.Count(p => p == PrimeType.Prime)];
            var count = 0;
            for (var i = 0; i < primes.Length; i++)
            {
                if (primes[i] == PrimeType.Prime)
                {
                    primeArray[count] = i;
                    count++;
                }
            }
            return primeArray;
        }

        public List<int> PrimesAsList(PrimeType[] primes)
        {               
            var primeList = new List<int>();
            int counter = 0;
            for (int i = 2; i < primes.Length; i++)
            {
                if (primes[i] == PrimeType.Prime)
                    primeList.Add(i);
            }
            return primeList;
        }

        public Dictionary<int, int> PrimesAsDictionary(PrimeType[] primes)
        {
            var primeDictionary = new Dictionary<int, int>();
            int counter = 0;
            for (int i = 2; i < primes.Length; i++)
            {
                if (primes[i] == PrimeType.Prime)
                    primeDictionary[counter++] = i;
            }
            return primeDictionary;
        }

        public void printAll(IEnumerable<int> collection)
        {
            int i = 0;
            foreach (int p in collection)
            {
                Console.Write((i++) + "->" + p + " ");
                if ((i + 1) % 5 == 0) Console.WriteLine();
            }
            Console.WriteLine();
        }

        private static PrimeType[] Eratostheness(int size)
        {
            PrimeType[] primes = new PrimeType[size];
            primes[0] = PrimeType.NotPrime;
            primes[1] = PrimeType.NotPrime;

            for (int i = 2; i * i < size; i++)
            {
                if (primes[i] == PrimeType.Prime)
                {
                    for (int j = i * i; j < size; j += i)
                    {
                        primes[j] = PrimeType.NotPrime;
                    }
                }
            }
            return primes;
        }

        static void Main(string[] args)
        {
            int maxPrime = 100;
            Eratosthenes eratosthenes = new Eratosthenes();
            if (args.Length >= 1)
                maxPrime = Int32.Parse(args[0]);

            PrimeType[] primes = eratosthenes.Sieve(maxPrime);
            Console.WriteLine("Aufgabe 1");
            for (int i = 0; i < maxPrime; i++)
            {
                Console.Write(i + ":" + primes[i] + " ");
                if ((i + 1) % 5 == 0) Console.WriteLine();
            }
            Console.WriteLine("\nAufgabe 2");
            eratosthenes.printAll(eratosthenes.PrimesAsArray(primes));
            Console.WriteLine("\nAufgabe 3");
            eratosthenes.printAll(eratosthenes.PrimesAsList(primes));
            Console.WriteLine("\nAufgabe 4");
            eratosthenes.printAll(eratosthenes.PrimesAsDictionary(primes).Select(z => z.Value).ToArray());

            Console.ReadLine();
        }
    }
}