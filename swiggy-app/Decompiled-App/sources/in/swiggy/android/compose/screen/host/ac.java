package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuDietaryFilterPreference f34649a;
    public final boolean b;

    public ac(MenuDietaryFilterPreference menuDietaryFilterPreference, boolean z) {
        menuDietaryFilterPreference.getClass();
        this.f34649a = menuDietaryFilterPreference;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return this.f34649a == acVar.f34649a && this.b == acVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f34649a.hashCode() * 31);
    }

    public final String toString() {
        return "MenuFilterSelectionState(dietaryPreference=" + this.f34649a + ", isImageViewSelected=" + this.b + ")";
    }
}
