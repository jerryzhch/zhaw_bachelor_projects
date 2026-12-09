const Player = require('./lib/jasmine_examples/Player.js')
const Song = require('./lib/jasmine_examples/Song.js')

var player = new Player()
var song = new Song("Paperback Writer")

player.play(song)

if (player.isPlaying) {
  console.log("Currently playing: ", player.currentlyPlayingSong.title)
}

// Aufruf Tests:
// npx jasmine spec/jasmine_examples/PlayerSpec.js