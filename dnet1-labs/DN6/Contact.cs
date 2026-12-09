using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Linq;
using System.Net;
using System.Reflection;
using System.Text;
using System.Text.RegularExpressions;

namespace DN6
{
    public class Contact : IComparable<Contact>
    {
        private static readonly PropertyInfo[] fields = typeof(Contact).GetProperties();

        public String Name { get; set; }
        public String Kurz { get; set; }
        public String Standort { get; set; }
        public String Kategorie { get; set; }
        public String EMail { get; set; }
        public String Tel { get; set; }
        public String Departement { get; set; }
        /*
        public IEnumerator<String> GetEnumerator()
        {
            yield return Name;
            yield return Kurz;
            yield return Standort;
            yield return Kategorie;
            yield return EMail;
            yield return Tel;
            yield return Departement;
        }*/
        public String ToVcf()
        {
            StringBuilder b = new StringBuilder();
            b.AppendLine("BEGIN:VCARD");
            b.AppendLine("VERSION:3.0");
            b.AppendLine($"N;CHARSET=ISO-8859-1:{Name};;;;");
            b.AppendLine($"FN;CHARSET=ISO-8859-1:{Name}");
            b.AppendLine("X-ABShowAs:COMPANY");
            b.AppendLine($"ADR;TYPE=work,pref;CHARSET=ISO-8859-1:;/Brunaupark;Giesshübelstrasse");
            b.AppendLine("BEGIN:VCARD");
            return b.ToString();
        }

        public override string ToString()
        {
            StringBuilder b = new StringBuilder();
            foreach (String s in this) { b.Append(s); b.Append(";"); }
            return b.ToString();
        }

        public Contact(string name, string kurz, string standort, string kategorie, string eMail, string tel, string dep)
        {
            Name = name;
            Kurz = kurz;
            Standort = standort;
            Kategorie = kategorie;
            EMail = eMail;
            Tel = tel;
            Departement = dep;
        }

        public int CompareTo(Contact other)
        {
            return (Name).CompareTo(other.Name);
        }


        public string addPhoneNumber()
        {
            //Tel = GetTelNumber(Kurz).Replace("(0)", "").Replace(" ", "");
            var req = WebRequest.Create("https://www.zhaw.ch/de/ueber-uns/person/" + Kurz + "/");
            WebResponse response = req.GetResponse();
            StreamReader reader = new StreamReader(response.GetResponseStream());
            for (string line = reader.ReadLine(); line != null; line = reader.ReadLine())
            {
                Regex r = new Regex("href=\"tel:(?<Telefon>[^\"]+)\">");
                Match match = r.Match(line);
                if (match.Success)
                {
                    Tel = r.Match(line).Groups["Telefon"].Value;
                    return Tel;
                }
            }
            return null;
        }


        public IEnumerator<String> GetEnumerator()
        {
            foreach (var info in fields)
                yield return (string)info.GetValue(this);
        }

        public IEnumerable<string> GetFieldNames()
        {
            foreach (var info in fields)
                yield return info.Name;
        }

    }
}