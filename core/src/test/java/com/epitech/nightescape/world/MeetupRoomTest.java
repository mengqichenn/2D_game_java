package com.epitech.nightescape.world;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.game.TimeEvent;
import org.junit.jupiter.api.Test;

/** Tests de {@link MeetupRoom}. */
class MeetupRoomTest {

    private final int gatherAt = TimeEvent.GATHERING.getMinute();

    private SecurityDoor newDoor() {
        return new SecurityDoor("basement_door", new Room("basement", -1));
    }

    private MeetupRoom newMeetup(SecurityDoor door) {
        MeetupRoom meetup = new MeetupRoom("meetup", 4, gatherAt);
        meetup.setSecurityDoor(door);
        return meetup;
    }

    @Test
    void corridorStaysWatchedBeforeTheGathering() {
        SecurityDoor door = newDoor();
        MeetupRoom meetup = newMeetup(door);
        meetup.onTimeChanged(gatherAt - 1);
        assertTrue(door.isCorridorWatched());
    }

    @Test
    void corridorIsNotWatchedAnymoreAtTheGathering() {
        SecurityDoor door = newDoor();
        MeetupRoom meetup = newMeetup(door);
        meetup.onTimeChanged(gatherAt);
        assertFalse(door.isCorridorWatched());
    }

    @Test
    void corridorStaysFreeAfterTheGathering() {
        SecurityDoor door = newDoor();
        MeetupRoom meetup = newMeetup(door);
        meetup.onTimeChanged(gatherAt + 30);
        assertFalse(door.isCorridorWatched());
    }

    @Test
    void worksWithoutADoor() {
        MeetupRoom meetup = new MeetupRoom("meetup", 4, gatherAt);
        meetup.onTimeChanged(gatherAt);
        // pas d'erreur : rien à prévenir
    }

    @Test
    void reactsWhenSubscribedToTheClock() {
        SecurityDoor door = newDoor();
        MeetupRoom meetup = newMeetup(door);
        GameClock clock = new GameClock();
        clock.addObserver(meetup);

        clock.advance(gatherAt - 1);
        assertTrue(door.isCorridorWatched());

        clock.advance(1);
        assertFalse(door.isCorridorWatched());
    }

    @Test
    void meetupAllowsTheBugGamePc() {
        MeetupRoom meetup = new MeetupRoom("meetup", 4, gatherAt);

        assertTrue(meetup.allows(InteractionType.USE_MEETUP_PC));
    }

    @Test
    void otherRoomsDoNotAllowTheBugGamePc() {
        Room other = new Room("other", 4);

        assertFalse(other.allows(InteractionType.USE_MEETUP_PC));
    }
}
