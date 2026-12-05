package androidx.compose.ui.semantics;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8227a;

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f8227a == ((k) obj).f8227a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8227a);
    }

    public final String toString() {
        int i2 = this.f8227a;
        if (i2 == 0) {
            return "Button";
        }
        if (i2 == 1) {
            return "Checkbox";
        }
        if (i2 == 2) {
            return "Switch";
        }
        if (i2 == 3) {
            return "RadioButton";
        }
        if (i2 == 4) {
            return "Tab";
        }
        if (i2 == 5) {
            return "Image";
        }
        if (i2 == 6) {
            return "DropdownList";
        }
        if (i2 == 7) {
            return "Picker";
        }
        return i2 == 8 ? "Carousel" : "Unknown";
    }
}
