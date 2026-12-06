package tv.own.owntv.features.live

import tv.own.owntv.core.live.EpgNowNext

/**
 * Whether the now/next [epg] shown for a channel has to be read again at [nowMs]: its "now" programme
 * has ended or, with nothing on air, its "next" one has started. An answer with neither is read again
 * only if the channel showed a guide earlier ([hadGuide]), so a failed re-read recovers while a channel
 * without any guide is not asked for one over and over.
 */
internal fun nowNextDue(epg: EpgNowNext?, hadGuide: Boolean, nowMs: Long): Boolean {
    val turnsOverAt = epg?.now?.stopMs ?: epg?.next?.startMs ?: return hadGuide
    return turnsOverAt <= nowMs
}
