package androidx.loader.app;

import androidx.collection.a1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LifecycleOwner f10889a;
    public final e b;

    public f(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.f10889a = lifecycleOwner;
        d dVar = e.f10887c;
        this.b = (e) new ViewModelProvider(viewModelStore, e.f10887c).get(e.class);
    }

    public final void b(String str, PrintWriter printWriter) {
        e eVar = this.b;
        if (eVar.f10888a.e() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i2 = 0; i2 < eVar.f10888a.e(); i2++) {
                b bVar = (b) eVar.f10888a.f(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(eVar.f10888a.c(i2));
                printWriter.print(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                printWriter.println(bVar.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println(bVar.f10884a);
                com.google.android.gms.auth.api.signin.internal.c cVar = bVar.f10884a;
                String strConcat = str2.concat("  ");
                cVar.getClass();
                printWriter.print(strConcat);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mListener=");
                printWriter.println(cVar.f20509a);
                if (cVar.b || cVar.f20512e) {
                    printWriter.print(strConcat);
                    printWriter.print("mStarted=");
                    printWriter.print(cVar.b);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(cVar.f20512e);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (cVar.f20510c || cVar.f20511d) {
                    printWriter.print(strConcat);
                    printWriter.print("mAbandoned=");
                    printWriter.print(cVar.f20510c);
                    printWriter.print(" mReset=");
                    printWriter.println(cVar.f20511d);
                }
                if (cVar.f20514g != null) {
                    printWriter.print(strConcat);
                    printWriter.print("mTask=");
                    printWriter.print(cVar.f20514g);
                    printWriter.print(" waiting=");
                    cVar.f20514g.getClass();
                    printWriter.println(false);
                }
                if (cVar.f20515h != null) {
                    printWriter.print(strConcat);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(cVar.f20515h);
                    printWriter.print(" waiting=");
                    cVar.f20515h.getClass();
                    printWriter.println(false);
                }
                if (bVar.f10885c != null) {
                    printWriter.print(str2);
                    printWriter.print("mCallbacks=");
                    printWriter.println(bVar.f10885c);
                    c cVar2 = bVar.f10885c;
                    String strConcat2 = str2.concat("  ");
                    cVar2.getClass();
                    printWriter.print(strConcat2);
                    printWriter.print("mDeliveredData=");
                    printWriter.println(cVar2.b);
                }
                printWriter.print(str2);
                printWriter.print("mData=");
                com.google.android.gms.auth.api.signin.internal.c cVar3 = bVar.f10884a;
                T value = bVar.getValue();
                cVar3.getClass();
                StringBuilder sb = new StringBuilder(64);
                if (value == 0) {
                    sb.append("null");
                } else {
                    Class<?> cls = value.getClass();
                    sb.append(cls.getSimpleName());
                    sb.append("{");
                    sb.append(Integer.toHexString(System.identityHashCode(cls)));
                    sb.append("}");
                }
                printWriter.println(sb.toString());
                printWriter.print(str2);
                printWriter.print("mStarted=");
                printWriter.println(bVar.hasActiveObservers());
            }
        }
    }

    public final void c() {
        a1 a1Var = this.b.f10888a;
        int iE = a1Var.e();
        for (int i2 = 0; i2 < iE; i2++) {
            ((b) a1Var.f(i2)).a();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.f10889a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
