using System.Drawing;
using Dn4.Properties;
using DN4;

namespace Dn4
{
    [Collidable(true)]
    internal class Spaceship : Orb
    {
        Image image;
        public Spaceship(string name, double x, double y, double vx, double vy, double m)
            : base(name, x, y, vx, vy, m)
        {
            image = (Bitmap)Resources.ResourceManager.GetObject(name);
        }

        public override void Draw(Graphics g)
        {
            g.DrawImage(image, (int)(pos[0] - (image.Width / 2) / 2), (int)(pos[1] - (image.Height / 2) / 2), (int)image.Width / 2, (int)image.Height / 2);
        }
    }
}