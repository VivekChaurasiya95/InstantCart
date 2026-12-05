package com.newrelic.agent.android.stats;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes.dex */
public class TicToc {
    private long endTime;
    private long startTime;
    private State state;

    public enum State {
        STOPPED,
        STARTED
    }

    public long duration() {
        return this.state == State.STARTED ? peek() : this.endTime - this.startTime;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public State getState() {
        return this.state;
    }

    public long peek() {
        long jNanoTime = System.nanoTime() / Constants.Network.MAX_PAYLOAD_SIZE;
        if (this.state == State.STARTED) {
            return jNanoTime - this.startTime;
        }
        return 0L;
    }

    public void setEndTime(long j2) {
        this.endTime = j2;
    }

    public void setStartTime(long j2) {
        this.startTime = j2;
    }

    public void setState(State state) {
        this.state = state;
    }

    public TicToc tic() {
        this.state = State.STARTED;
        this.startTime = System.nanoTime() / Constants.Network.MAX_PAYLOAD_SIZE;
        return this;
    }

    public long toc() {
        long jNanoTime = System.nanoTime() / Constants.Network.MAX_PAYLOAD_SIZE;
        this.endTime = jNanoTime;
        if (this.state != State.STARTED) {
            return -1L;
        }
        this.state = State.STOPPED;
        return jNanoTime - this.startTime;
    }
}
