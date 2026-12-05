package in.swiggy.android.tejas.feature.bot;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final String prompt;

    @NotNull
    private final String text;

    public f(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.prompt = str;
        this.text = str2;
    }

    public final String a() {
        return this.prompt;
    }

    public final String b() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.prompt, fVar.prompt) && Intrinsics.e(this.text, fVar.text);
    }

    public final int hashCode() {
        return this.text.hashCode() + (this.prompt.hashCode() * 31);
    }

    public final String toString() {
        return l.q("Nudge(prompt=", this.prompt, ", text=", this.text, ")");
    }
}
