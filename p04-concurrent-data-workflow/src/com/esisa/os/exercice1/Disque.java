package com.esisa.os.exercice1;
import javax.swing.*;
import java.awt.*;
    import java.awt.event.MouseAdapter;
    import java.awt.event.MouseEvent;
    import java.util.Random;

    public class Disque extends JPanel implements Runnable {
        private static final long serialVersionUID = 1L;

        private Thread runner;
        private Color color;
        private int x, y, radius;
        private int step = 5;

        private Screen screen;

        public Disque(int x, int y, int radius, Screen screen) {
            this.x = x;
            this.y = y;
            this.radius = radius;
            this.screen = screen;
            this.color = generateRandomColor();

            setLocation(x, y);
            setSize(radius * 2, radius * 2);
            setBounds(x - radius, y - radius, radius * 2, radius * 2);
        }
        
        

        public Disque(int x, int y,Screen screen) {
			super();
			this.x = x;
			this.y = y;
			this.screen = screen;
		}



		private Color generateRandomColor() {
            Random random = new Random();
            float r = random.nextFloat();
            float g = random.nextFloat();
            float b = random.nextFloat();
            return new Color(r, g, b);
        }

        public void start() {
        	runner = new Thread(this);
            runner.start();
        }

        @Override
        public void run() {
            do {
                int direction = (int) (Math.random() * 4);
                move(direction);
                repaint();

                int pauseTime = (int) (Math.random() * 4000) + 2000;
                pause(pauseTime);
            } while (true);
        }

        private void move(int direction) {
            switch (direction) {
                case 0: 
                    x += step;
                    break;
                case 1: 
                    x -= step;
                    break;
                case 2: 
                    y += step;
                    break;
                case 3: 
                    y -= step;
                    break;
            }
            x = Math.max(radius, Math.min(screen.getWidth() - radius, x));
            y = Math.max(radius, Math.min(screen.getHeight() - radius, y));

            setLocation(x - radius, y - radius);
            repaint();
        }

        private void pause(int milliseconds) {
            try {
                Thread.sleep(milliseconds);
            } catch (InterruptedException e) {
            }
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(color);
            g.fillOval(0, 0, radius * 2, radius * 2);
        }

		public Thread getRunner() {
			return runner;
		}

		public void setRunner(Thread runner) {
			this.runner = runner;
		}

		public Color getColor() {
			return color;
		}

		public void setColor(Color color) {
			this.color = color;
		}

		public int getX() {
			return x;
		}

		public void setX(int x) {
			this.x = x;
		}

		public int getY() {
			return y;
		}

		public void setY(int y) {
			this.y = y;
		}

		public int getRadius() {
			return radius;
		}

		public void setRadius(int radius) {
			this.radius = radius;
		}

		public int getStep() {
			return step;
		}

		public void setStep(int step) {
			this.step = step;
		}

		public Screen getScreen() {
			return screen;
		}

		public void setScreen(Screen screen) {
			this.screen = screen;
		}

		public static long getSerialversionuid() {
			return serialVersionUID;
		}
		
		
        
        
    }

