package com.example.zombieknight.game

import com.example.zombieknight.game.Action.*

class Player (
    start: Vec2,
    private val platforms: List<Tile>,
    private val input: Input
) : Entity(Vec2(64f, 64f)) {

    private val runFrames = loadFrames("player/run", "Run", 18)
    private val idleFrames = loadFrames("player/idle", "Idle", 10)
    private val jumpFrames = loadFrames("player/jump", "Jump", 10)
    private val attackFrames = loadFrames("player/attack", "Attack", 10)

    private val jumpSound = addSound("jump_sound")
    private val slashSound = addSound("slash_sound")
    private val portalSound = addSound("portal_sound")
    val hitSound = addSound("player_hit")

    private var animateJump = false
    private var animateFire = false
    var facingLeft = false


}