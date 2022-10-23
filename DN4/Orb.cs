using System;
using System.Collections.Generic;
using System.Drawing;

namespace DN4
{
    public  abstract class Orb
    {
        const double G = 30; //6.673e-11

        protected Bitmap bitmap;
        protected Vektor posNew, pos;
        protected Vektor v0;
        protected string name;
        protected double masse;

        public Vektor Pos
        {
            get { return pos; }
        }

        public Vektor Velocity
        {
            get { return v0; }
        }

        public double Mass
        {
            get { return masse; }
        }
        public abstract void Draw(Graphics g);

        public void Move()
        {
            pos = posNew;
        }

        public Orb(string name, double x, double y, double vx, double vy, double m)
        {
            // TODO
            // bestimme Bitmap aus Resource via Namen
            bitmap = (Bitmap)Resources.ResourceManager.GetObject(name);
            bitmap.MakeTransparent(bitmap.GetPixel(1, 1));
            pos = new Vektor(x, y, 0);
            v0 = new Vektor(vx, vy, 0);
            masse = m;
            this.name = name;
        }

        public virtual void CalcPosNew(IList<Orb> space)
        {

            // TODO
            // berechne neue Beschleunigung (Gesamtbeschleunigung = alle Einzelbeschleunigungen)
            Vektor a = new Vektor(0, 0, 0);
            foreach (Orb orb in space)
            {
                if (orb != this)
                {
                    Vektor d = orb.Pos - pos;
                    double r = (double)d;
                    a += (G * orb.Mass / (r * r * r)) * d;
                }
                
            }

            //neue Position berechnen
            double t = 3;
            posNew = pos + v0 * t + (t * t) * a;
            v0 = v0 + t * a;
        }

        public override string ToString()
        {
            return name;
        }


    }
    public struct Vector
    {
        double x, y, z;
        const double EPS = 1E-10;

        //Konstruktor
        public Vector(double x, double y, double z)
        {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        public static Vector operator +(Vector a, Vector b)
        {
            return new Vector(a.x + b.x, a.y + b.y, a.z + b.z);
        }

        public static Vector operator -(Vector a, Vector b)
        {
            return new Vector(a.x - b.x, a.y - b.y, a.z - b.z);
        }

        public static Vector operator *(Vector a, Vector b)
        {
            return new Vector(a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x);
        }


        public static Vector operator *(double s, Vector a)
        {
            return new Vector(a.x * s, a.y * s, a.z * s);
        }

        public static Vector operator *(Vector a, double skalar)
        {
            return skalar * a;
        }

        public double this[int index]
        {
            get
            {
                return index switch
                {
                    0 => x,
                    1 => y,
                    2 => z,
                    _ => throw new IndexOutOfRangeException(),
                };
            }

            set
            {
                switch (index)
                {
                    case 0:
                        x = value;
                        break;
                    case 1:
                        y = value;
                        break;
                    case 2:
                        z = value;
                        break;
                    default:
                        throw new IndexOutOfRangeException();
                }
            }
        }

        public static Vector operator /(Vector a, double s)
        {
            return new Vector(a.x / s, a.y / s, a.z / s);
        }

        private static bool NearlyEqual(double a, double b)
        {
            const double epsilon = 1E-10;
            const double minNormal = 2.2250738585072014E-308d;
            var absA = Math.Abs(a);
            var absB = Math.Abs(b);
            var diff = Math.Abs(a - b);
            if (a.Equals(b))
            {
                return true;
            }
            else if (a == 0 || b == 0 || absA + absB < minNormal)
            {
                return diff < (epsilon * minNormal);
            }
            else
            {
                return diff / (absA + absB) < epsilon;
            }
        }
        public static explicit operator double(Vector v)
        {
            return Math.Sqrt(v.x * v.x + v.y * v.y + v.z * v.z);
        }

        public static implicit operator Vector(double x)
        {
            return new Vector(x, 0, 0);
        }

        public override string ToString(){
            return "["+x+" "+y+" "+z+"]";
        }
        public override bool Equals(object obj)
        {
            return obj != null && Equals((Vector)obj);
        }

        public static bool operator ==(Vector a, Vector b)
        {
            return NearlyEqual(a.x, b.x) && NearlyEqual(a.y, b.y) && NearlyEqual(a.z, b.z);
        }

        public static bool operator !=(Vector a, Vector b)
        {
            return !(a == b);
        }

        public bool Equals(Vector other)
        {
            return this == other;
        }

        public override int GetHashCode()
        {
            return HashCode.Combine(x, y, z);
        }

    }

    internal class MainClass
    {
        public static void Test()
        {
            Vector a = new Vector(1, 2, 3);
            Vector b = new Vector(4, 5, 6);
            Vector c = a * b;
            Console.WriteLine(c);
        }

        public static void Main(string[] args)
        {
            Test();
        }
    }
}