package in.swiggy.android.tejas.feature.menu.fixture;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private static final String ASSET_ROOT = "menu-comparison";

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String HEADER_CROSS_SELL_FIXTURE_FILE = "menuComparisonCrossSellFixtureFile";

    @NotNull
    public static final String HEADER_FIXTURE_FILE = "menuComparisonFixtureFile";

    @NotNull
    public static final String HEADER_FIXTURE_ID = "menuComparisonFixtureId";

    @NotNull
    private static final String JSON_EXTENSION = ".json";

    @NotNull
    private final String assetPath;

    public b(String str) {
        this.assetPath = str;
    }

    public final String a() {
        return this.assetPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.assetPath, ((b) obj).assetPath);
    }

    public final int hashCode() {
        return this.assetPath.hashCode();
    }

    public final String toString() {
        return w.D("MenuComparisonFixture(assetPath=", this.assetPath, ")");
    }
}
