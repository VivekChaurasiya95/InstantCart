package rx.exceptions;

import com.facebook.appevents.codeless.i;
import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends i {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f90975c;

    public /* synthetic */ a(Object obj, int i2) {
        this.b = i2;
        this.f90975c = obj;
    }

    @Override // com.facebook.appevents.codeless.i
    public final Object B() {
        switch (this.b) {
            case 0:
                return (PrintStream) this.f90975c;
            default:
                return (PrintWriter) this.f90975c;
        }
    }

    @Override // com.facebook.appevents.codeless.i
    public final void F(String str) {
        int i2 = this.b;
        Object obj = this.f90975c;
        switch (i2) {
            case 0:
                ((PrintStream) obj).println((Object) str);
                break;
            default:
                ((PrintWriter) obj).println((Object) str);
                break;
        }
    }
}
