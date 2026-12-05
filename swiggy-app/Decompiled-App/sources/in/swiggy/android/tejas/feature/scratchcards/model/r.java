package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class r {

    @NotNull
    public static final q Companion = new q(0);

    @NotNull
    private final String answer;

    @NotNull
    private final String question;

    public /* synthetic */ r(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, p.INSTANCE.getDescriptor());
            throw null;
        }
        this.question = str;
        this.answer = str2;
    }

    public static final /* synthetic */ void a(r rVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, rVar.question);
        bVar.z(serialDescriptor, 1, rVar.answer);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.question, rVar.question) && Intrinsics.e(this.answer, rVar.answer);
    }

    public final int hashCode() {
        return this.answer.hashCode() + (this.question.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("Faq(question=", this.question, ", answer=", this.answer, ")");
    }

    public r(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.question = str;
        this.answer = str2;
    }
}
