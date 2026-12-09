using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace DN5
{
    [AttributeUsage(AttributeTargets.All, Inherited = true)]
    class Collidable : Attribute
    {
        private bool isCollidable;

        public bool GetCollidable()
        {
            return isCollidable;
        }

        public Collidable(bool collidable)
        {
            this.isCollidable = collidable;
        }

        public Collidable()
        {
            isCollidable = false;
        }
    }
}