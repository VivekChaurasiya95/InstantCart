package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0010\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000f\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ELEVATION_LEVEL_INVALID", "ELEVATION_LEVEL_BACKGROUND_LEVEL", "ELEVATION_LEVEL_ONE_LABEL", "ELEVATION_LEVEL_BUTTON", "ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS", "ELEVATION_LEVEL_HALFCARDS_AND_POPUPS", "ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE", "ELEVATION_LEVEL_SKIM", "ELEVATION_LEVEL_LIFTED", "ELEVATION_LEVEL_LIFTED_NEGATIVE", "ELEVATION_LEVEL_RAISED", "ELEVATION_LEVEL_FLOATING", "ELEVATION_LEVEL_FLOATING_NEGATIVE", "ELEVATION_LEVEL_NONE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_BACKGROUND_LEVEL;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_BUTTON;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_FLOATING;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_FLOATING_NEGATIVE;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_HALFCARDS_AND_POPUPS;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_LIFTED;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_LIFTED_NEGATIVE;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_NONE;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_ONE_LABEL;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_RAISED;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_SKIM;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ElevationLevel implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ElevationLevel> ADAPTER = new d6(kotlin.jvm.internal.q.a(ElevationLevel.class), Syntax.PROTO_3, ELEVATION_LEVEL_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26716a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ElevationLevel a(int i2) {
            switch (i2) {
                case 0:
                    return ELEVATION_LEVEL_INVALID.INSTANCE;
                case 1:
                    return ELEVATION_LEVEL_BACKGROUND_LEVEL.INSTANCE;
                case 2:
                    return ELEVATION_LEVEL_ONE_LABEL.INSTANCE;
                case 3:
                    return ELEVATION_LEVEL_BUTTON.INSTANCE;
                case 4:
                    return ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS.INSTANCE;
                case 5:
                    return ELEVATION_LEVEL_HALFCARDS_AND_POPUPS.INSTANCE;
                case 6:
                    return ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE.INSTANCE;
                case 7:
                    return ELEVATION_LEVEL_SKIM.INSTANCE;
                case 8:
                    return ELEVATION_LEVEL_LIFTED.INSTANCE;
                case 9:
                    return ELEVATION_LEVEL_LIFTED_NEGATIVE.INSTANCE;
                case 10:
                    return ELEVATION_LEVEL_RAISED.INSTANCE;
                case 11:
                    return ELEVATION_LEVEL_FLOATING.INSTANCE;
                case 12:
                    return ELEVATION_LEVEL_FLOATING_NEGATIVE.INSTANCE;
                case 13:
                    return ELEVATION_LEVEL_NONE.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_BACKGROUND_LEVEL;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_BACKGROUND_LEVEL extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_BACKGROUND_LEVEL INSTANCE = new ELEVATION_LEVEL_BACKGROUND_LEVEL();

        private ELEVATION_LEVEL_BACKGROUND_LEVEL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_BACKGROUND_LEVEL);
        }

        public final int hashCode() {
            return 281461268;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_BACKGROUND_LEVEL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_BUTTON;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_BUTTON extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_BUTTON INSTANCE = new ELEVATION_LEVEL_BUTTON();

        private ELEVATION_LEVEL_BUTTON() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_BUTTON);
        }

        public final int hashCode() {
            return 1053347187;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_BUTTON";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS INSTANCE = new ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS();

        private ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS);
        }

        public final int hashCode() {
            return -1839918886;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_CARDS_AND_NAVIGATIONS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_FLOATING;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_FLOATING extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_FLOATING INSTANCE = new ELEVATION_LEVEL_FLOATING();

        private ELEVATION_LEVEL_FLOATING() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_FLOATING);
        }

        public final int hashCode() {
            return 1772494343;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_FLOATING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_FLOATING_NEGATIVE;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_FLOATING_NEGATIVE extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_FLOATING_NEGATIVE INSTANCE = new ELEVATION_LEVEL_FLOATING_NEGATIVE();

        private ELEVATION_LEVEL_FLOATING_NEGATIVE() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_FLOATING_NEGATIVE);
        }

        public final int hashCode() {
            return -984619155;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_FLOATING_NEGATIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_HALFCARDS_AND_POPUPS;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_HALFCARDS_AND_POPUPS extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_HALFCARDS_AND_POPUPS INSTANCE = new ELEVATION_LEVEL_HALFCARDS_AND_POPUPS();

        private ELEVATION_LEVEL_HALFCARDS_AND_POPUPS() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_HALFCARDS_AND_POPUPS);
        }

        public final int hashCode() {
            return -349734401;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_HALFCARDS_AND_POPUPS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE INSTANCE = new ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE();

        private ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE);
        }

        public final int hashCode() {
            return 659194485;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_HALFCARDS_AND_POPUPS_NEGATIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_INVALID extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_INVALID INSTANCE = new ELEVATION_LEVEL_INVALID();

        private ELEVATION_LEVEL_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_INVALID);
        }

        public final int hashCode() {
            return 12456886;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_LIFTED;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_LIFTED extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_LIFTED INSTANCE = new ELEVATION_LEVEL_LIFTED();

        private ELEVATION_LEVEL_LIFTED() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_LIFTED);
        }

        public final int hashCode() {
            return 1328139051;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_LIFTED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_LIFTED_NEGATIVE;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_LIFTED_NEGATIVE extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_LIFTED_NEGATIVE INSTANCE = new ELEVATION_LEVEL_LIFTED_NEGATIVE();

        private ELEVATION_LEVEL_LIFTED_NEGATIVE() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_LIFTED_NEGATIVE);
        }

        public final int hashCode() {
            return 1592967881;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_LIFTED_NEGATIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_NONE;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_NONE extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_NONE INSTANCE = new ELEVATION_LEVEL_NONE();

        private ELEVATION_LEVEL_NONE() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_NONE);
        }

        public final int hashCode() {
            return -275647047;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_NONE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_ONE_LABEL;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_ONE_LABEL extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_ONE_LABEL INSTANCE = new ELEVATION_LEVEL_ONE_LABEL();

        private ELEVATION_LEVEL_ONE_LABEL() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_ONE_LABEL);
        }

        public final int hashCode() {
            return -217683526;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_ONE_LABEL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_RAISED;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_RAISED extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_RAISED INSTANCE = new ELEVATION_LEVEL_RAISED();

        private ELEVATION_LEVEL_RAISED() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_RAISED);
        }

        public final int hashCode() {
            return 1492614201;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_RAISED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$ELEVATION_LEVEL_SKIM;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ELEVATION_LEVEL_SKIM extends ElevationLevel {

        @NotNull
        public static final ELEVATION_LEVEL_SKIM INSTANCE = new ELEVATION_LEVEL_SKIM();

        private ELEVATION_LEVEL_SKIM() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ELEVATION_LEVEL_SKIM);
        }

        public final int hashCode() {
            return -275502083;
        }

        public final String toString() {
            return "ELEVATION_LEVEL_SKIM";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ElevationLevel$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ElevationLevel;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ElevationLevel {
        public final int b;

        public Unrecognized(int i2) {
            super(i2, null);
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
        }

        @Override // com.swiggy.gandalf.widgets.v2.ElevationLevel, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26730a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ElevationLevel(int i2) {
        this.f26716a = i2;
    }

    @NotNull
    public static final ElevationLevel fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26730a() {
        return this.f26716a;
    }

    public /* synthetic */ ElevationLevel(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
