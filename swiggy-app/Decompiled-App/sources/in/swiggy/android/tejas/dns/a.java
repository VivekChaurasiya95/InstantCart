package in.swiggy.android.tejas.dns;

import java.util.function.Supplier;
import org.apache.commons.io.IOCase;
import org.apache.commons.io.input.CharSequenceInputStream;
import org.apache.commons.io.input.ReaderInputStream;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66140a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f66140a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i2 = this.f66140a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return c.a((c) obj);
            case 1:
                return IOCase.lambda$forName$1((String) obj);
            case 2:
                return ((CharSequenceInputStream.Builder) obj).lambda$setCharsetEncoder$1();
            default:
                return ((ReaderInputStream.Builder) obj).lambda$setCharsetEncoder$0();
        }
    }
}
