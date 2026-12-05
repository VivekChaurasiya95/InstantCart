package androidx.compose.ui.hapticfeedback;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7450a;

    public /* synthetic */ b(int i2) {
        this.f7450a = i2;
    }

    public static final /* synthetic */ b a(int i2) {
        return new b(i2);
    }

    public static final boolean b(int i2, int i3) {
        return i2 == i3;
    }

    public final /* synthetic */ int c() {
        return this.f7450a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f7450a == ((b) obj).f7450a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7450a);
    }

    public final String toString() {
        int i2 = this.f7450a;
        if (i2 == 16) {
            return "Confirm";
        }
        if (i2 == 6) {
            return "ContextClick";
        }
        if (i2 == 13) {
            return "GestureEnd";
        }
        if (i2 == 23) {
            return "GestureThresholdActivate";
        }
        if (i2 == 3) {
            return "KeyboardTap";
        }
        if (i2 == 0) {
            return "LongPress";
        }
        if (i2 == 17) {
            return "Reject";
        }
        if (i2 == 27) {
            return "SegmentFrequentTick";
        }
        if (i2 == 26) {
            return "SegmentTick";
        }
        if (i2 == 9) {
            return "TextHandleMove";
        }
        if (i2 == 22) {
            return "ToggleOff";
        }
        if (i2 == 21) {
            return "ToggleOn";
        }
        return i2 == 1 ? "VirtualKey" : "Invalid";
    }
}
