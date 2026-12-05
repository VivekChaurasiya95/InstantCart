package org.slf4j.helpers;

/* JADX INFO: loaded from: classes8.dex */
enum Reporter$Level {
    DEBUG(0),
    INFO(1),
    WARN(2),
    ERROR(3);

    int levelInt;

    Reporter$Level(int i2) {
        this.levelInt = i2;
    }

    private int getLevelInt() {
        return this.levelInt;
    }
}
