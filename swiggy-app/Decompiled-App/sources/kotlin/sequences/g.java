package kotlin.sequences;

import in.swiggy.android.compose.screen.host.e4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87516a;
    public final Sequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f87517c;

    public g(Sequence sequence, Function1 function1, int i2) {
        this.f87516a = i2;
        switch (i2) {
            case 1:
                sequence.getClass();
                this.b = sequence;
                this.f87517c = function1;
                break;
            default:
                sequence.getClass();
                function1.getClass();
                this.b = sequence;
                this.f87517c = function1;
                break;
        }
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.f87516a) {
            case 0:
                return new f(this);
            case 1:
                return new f(this, (byte) 0);
            default:
                ArrayList arrayListP = s.p((i) this.b);
                e0.t(arrayListP, (e4) this.f87517c);
                return arrayListP.iterator();
        }
    }

    public g(i iVar, e4 e4Var) {
        this.f87516a = 2;
        this.b = iVar;
        this.f87517c = e4Var;
    }
}
