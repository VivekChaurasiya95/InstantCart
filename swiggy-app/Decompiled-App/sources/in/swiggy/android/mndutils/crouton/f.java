package in.swiggy.android.mndutils.crouton;

import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57091a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57092c;

    public /* synthetic */ f(int i2, boolean z, Integer num, String str) {
        this.f57091a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i2 & 4) == 0) {
            this.f57092c = null;
        } else {
            this.f57092c = str;
        }
    }
}
