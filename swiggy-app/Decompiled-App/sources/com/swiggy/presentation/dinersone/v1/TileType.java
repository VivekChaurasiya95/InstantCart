package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TileType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TILE_TYPE_INVALID", "TILE_TYPE_EVENTS_SMALL", "TILE_TYPE_EVENTS_LARGE", "TILE_TYPE_EVENTS_SMALL_V2", "Unrecognized", "Companion", "Lcom/swiggy/presentation/dinersone/v1/TileType$TILE_TYPE_EVENTS_LARGE;", "Lcom/swiggy/presentation/dinersone/v1/TileType$TILE_TYPE_EVENTS_SMALL;", "Lcom/swiggy/presentation/dinersone/v1/TileType$TILE_TYPE_EVENTS_SMALL_V2;", "Lcom/swiggy/presentation/dinersone/v1/TileType$TILE_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/TileType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class TileType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<TileType> ADAPTER = new z3(kotlin.jvm.internal.q.a(TileType.class), Syntax.PROTO_3, TILE_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27060a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TileType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/dinersone/v1/TileType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static TileType a(int i2) {
            if (i2 == 0) {
                return TILE_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return TILE_TYPE_EVENTS_SMALL.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : TILE_TYPE_EVENTS_SMALL_V2.INSTANCE;
            }
            return TILE_TYPE_EVENTS_LARGE.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TileType$TILE_TYPE_EVENTS_LARGE;", "Lcom/swiggy/presentation/dinersone/v1/TileType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TILE_TYPE_EVENTS_LARGE extends TileType {

        @NotNull
        public static final TILE_TYPE_EVENTS_LARGE INSTANCE = new TILE_TYPE_EVENTS_LARGE();

        private TILE_TYPE_EVENTS_LARGE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TILE_TYPE_EVENTS_LARGE);
        }

        public final int hashCode() {
            return -1511668280;
        }

        public final String toString() {
            return "TILE_TYPE_EVENTS_LARGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TileType$TILE_TYPE_EVENTS_SMALL;", "Lcom/swiggy/presentation/dinersone/v1/TileType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TILE_TYPE_EVENTS_SMALL extends TileType {

        @NotNull
        public static final TILE_TYPE_EVENTS_SMALL INSTANCE = new TILE_TYPE_EVENTS_SMALL();

        private TILE_TYPE_EVENTS_SMALL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TILE_TYPE_EVENTS_SMALL);
        }

        public final int hashCode() {
            return -1504862316;
        }

        public final String toString() {
            return "TILE_TYPE_EVENTS_SMALL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TileType$TILE_TYPE_EVENTS_SMALL_V2;", "Lcom/swiggy/presentation/dinersone/v1/TileType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TILE_TYPE_EVENTS_SMALL_V2 extends TileType {

        @NotNull
        public static final TILE_TYPE_EVENTS_SMALL_V2 INSTANCE = new TILE_TYPE_EVENTS_SMALL_V2();

        private TILE_TYPE_EVENTS_SMALL_V2() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TILE_TYPE_EVENTS_SMALL_V2);
        }

        public final int hashCode() {
            return -484526297;
        }

        public final String toString() {
            return "TILE_TYPE_EVENTS_SMALL_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TileType$TILE_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/TileType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TILE_TYPE_INVALID extends TileType {

        @NotNull
        public static final TILE_TYPE_INVALID INSTANCE = new TILE_TYPE_INVALID();

        private TILE_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TILE_TYPE_INVALID);
        }

        public final int hashCode() {
            return -705825628;
        }

        public final String toString() {
            return "TILE_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TileType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/TileType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends TileType {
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

        @Override // com.swiggy.presentation.dinersone.v1.TileType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27060a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private TileType(int i2) {
        this.f27060a = i2;
    }

    @NotNull
    public static final TileType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27060a() {
        return this.f27060a;
    }

    public /* synthetic */ TileType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
