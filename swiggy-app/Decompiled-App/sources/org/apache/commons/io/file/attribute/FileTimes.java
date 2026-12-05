package org.apache.commons.io.file.attribute;

import j$.time.Instant;
import j$.time.TimeConversions;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.Date;

/* JADX INFO: loaded from: classes8.dex */
public final class FileTimes {
    static final long WINDOWS_EPOCH_OFFSET = -116444736000000000L;
    public static final FileTime EPOCH = FileTime.from(TimeConversions.convert(Instant.EPOCH));
    private static final long HUNDRED_NANOS_PER_SECOND = 10000000;
    static final long HUNDRED_NANOS_PER_MILLISECOND = 10000;

    private FileTimes() {
    }

    public static FileTime minusMillis(FileTime fileTime, long j2) {
        return FileTime.from(TimeConversions.convert(TimeConversions.convert(fileTime.toInstant()).minusMillis(j2)));
    }

    public static FileTime minusNanos(FileTime fileTime, long j2) {
        return FileTime.from(TimeConversions.convert(TimeConversions.convert(fileTime.toInstant()).minusNanos(j2)));
    }

    public static FileTime minusSeconds(FileTime fileTime, long j2) {
        return FileTime.from(TimeConversions.convert(TimeConversions.convert(fileTime.toInstant()).minusSeconds(j2)));
    }

    public static FileTime now() {
        return FileTime.from(TimeConversions.convert(Instant.now()));
    }

    public static Date ntfsTimeToDate(long j2) {
        return new Date(Math.floorDiv(Math.addExact(j2, WINDOWS_EPOCH_OFFSET), HUNDRED_NANOS_PER_MILLISECOND));
    }

    public static FileTime ntfsTimeToFileTime(long j2) {
        long jAddExact = Math.addExact(j2, WINDOWS_EPOCH_OFFSET);
        long j3 = HUNDRED_NANOS_PER_SECOND;
        return FileTime.from(TimeConversions.convert(Instant.ofEpochSecond(Math.floorDiv(jAddExact, j3), Math.floorMod(jAddExact, j3) * 100)));
    }

    public static FileTime plusMillis(FileTime fileTime, long j2) {
        return FileTime.from(TimeConversions.convert(TimeConversions.convert(fileTime.toInstant()).plusMillis(j2)));
    }

    public static FileTime plusNanos(FileTime fileTime, long j2) {
        return FileTime.from(TimeConversions.convert(TimeConversions.convert(fileTime.toInstant()).plusNanos(j2)));
    }

    public static FileTime plusSeconds(FileTime fileTime, long j2) {
        return FileTime.from(TimeConversions.convert(TimeConversions.convert(fileTime.toInstant()).plusSeconds(j2)));
    }

    public static void setLastModifiedTime(Path path) throws IOException {
        Files.setLastModifiedTime(path, now());
    }

    public static Date toDate(FileTime fileTime) {
        if (fileTime != null) {
            return new Date(fileTime.toMillis());
        }
        return null;
    }

    public static FileTime toFileTime(Date date) {
        if (date != null) {
            return FileTime.fromMillis(date.getTime());
        }
        return null;
    }

    public static long toNtfsTime(FileTime fileTime) {
        Instant instantConvert = TimeConversions.convert(fileTime.toInstant());
        return Math.subtractExact((instantConvert.getEpochSecond() * HUNDRED_NANOS_PER_SECOND) + ((long) (instantConvert.getNano() / 100)), WINDOWS_EPOCH_OFFSET);
    }

    public static long toNtfsTime(Date date) {
        return Math.subtractExact(date.getTime() * HUNDRED_NANOS_PER_MILLISECOND, WINDOWS_EPOCH_OFFSET);
    }
}
