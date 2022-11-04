using DN4;

using System;
using System.Collections.Generic;
using System.Windows.Forms;
using Timer = System.Windows.Forms.Timer;

namespace Dn4
{
    public partial class Form1 : Form
    {
        private IList<Orb> celectial_bodies = new List<Orb>();
        private Spaceship spaceship;
        private Timer timer1;
        public Form1()
        {
            InitializeComponent();
            spaceship = new Spaceship("enterprise", 600, 230, 3, 0, 1);
            celectial_bodies.Add(spaceship);

            //Aufgabe 3.2
            celectial_bodies.Add(new Planet("jupiter", 600, 400, -0.099, 0, 100));
            celectial_bodies.Add(new Planet("mars", 300, 400, 0, 1.5, 4));
            celectial_bodies.Add(new Planet("merkur", 200, 200, 0, -1.5, 4));

            //Aufgabe 3
            timer1 = new Timer();
            timer1.Enabled = true;
            timer1.Interval = 50;
            timer1.Start();
            timer1.Tick += new EventHandler(timer1_Tick);
        }
    

        private void Form1_Load(object sender, EventArgs e)
        {

        }


        protected override void OnPaint(PaintEventArgs e)
        {
            foreach (Orb orb in celectial_bodies)
            {
                orb.Draw(e.Graphics);
            }
        }


        private void Collide(Orb orb)
        {
            object[] attributes = orb.GetType().GetCustomAttributes(typeof(CollidableAttribute), true);
            CollidableAttribute co = (CollidableAttribute)attributes[0];
            if (co.GetCollidable())
            {
                PlaySound("explosion.wav");
                orb.Mass = 0;
                //space.Remove(orb);
            }
        }
        private void timer1_Tick(object sender, EventArgs e)
        {
            foreach (Orb orb in celectial_bodies) orb.CalcPosNew(celectial_bodies);
            foreach (Orb orb in celectial_bodies) orb.Move();
            this.Refresh();
        }
    }
}