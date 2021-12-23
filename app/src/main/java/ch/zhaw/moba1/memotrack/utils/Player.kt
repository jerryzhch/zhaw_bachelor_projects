package ch.zhaw.moba1.memotrack.utils

data class Player(val playerInfo: Map<String, PlayerInfo>) {
    data class PlayerInfo(val stats: Array<Score>) {
    }
}
