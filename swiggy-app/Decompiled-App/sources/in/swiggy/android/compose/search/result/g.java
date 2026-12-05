package in.swiggy.android.compose.search.result;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36862a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f36863c;

    public /* synthetic */ g(m mVar, h hVar, int i2) {
        this.f36862a = i2;
        this.b = mVar;
        this.f36863c = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.f36862a;
        h hVar = this.f36863c;
        m mVar = this.b;
        switch (i2) {
            case 0:
                Collection collectionValues = mVar.D.values();
                if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((h) it.next()) == hVar) {
                            if (mVar.q(hVar)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                return Boolean.valueOf(mVar.n(hVar));
        }
    }
}
