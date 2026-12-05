package kotlinx.datetime.internal.format.parser;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f88393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f88394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.datetime.internal.format.q f88395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f88396f;

    /* JADX WARN: Illegal instructions before constructor call */
    public s(Integer num, Integer num2, kotlinx.datetime.internal.format.q qVar, String str, boolean z) {
        Integer num3 = num.equals(num2) ? num : null;
        super(num3, str);
        this.f88393c = num;
        this.f88394d = num2;
        this.f88395e = qVar;
        this.f88396f = z;
        if (num3 != null) {
            IntRange intRange = new IntRange(1, 9, 1);
            int iIntValue = num3.intValue();
            if (1 > iIntValue || iIntValue > intRange.b) {
                kotlinx.io.a.k("Invalid length for field ", str, ComposeSessionReplayConstants.Formats.COLON_SPACE, num3);
                throw null;
            }
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.c
    public final e a(String str, int i2, int i3, Object obj) {
        Integer numValueOf;
        Integer num = this.f88394d;
        if (num != null && i3 - i2 > num.intValue()) {
            return new com.airbnb.lottie.parser.l(num.intValue(), 7);
        }
        Integer num2 = this.f88393c;
        if (num2 != null && i3 - i2 < num2.intValue()) {
            return new com.airbnb.lottie.parser.l(num2.intValue(), 6);
        }
        int iCharAt = 0;
        while (true) {
            if (i2 >= i3) {
                numValueOf = Integer.valueOf(iCharAt);
                break;
            }
            iCharAt = (iCharAt * 10) + (str.charAt(i2) - '0');
            if (iCharAt < 0) {
                numValueOf = null;
                break;
            }
            i2++;
        }
        if (numValueOf == null) {
            return d.f88377a;
        }
        boolean z = this.f88396f;
        int iIntValue = numValueOf.intValue();
        if (z) {
            iIntValue = -iIntValue;
        }
        Object objB = this.f88395e.b(obj, Integer.valueOf(iIntValue));
        if (objB == null) {
            return null;
        }
        return new in.swiggy.dls.dodigitalmenu.databinding.f(objB);
    }
}
