package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.os.ParcelFileDescriptor;
import android.view.View;
import in.swiggy.dls.do_component_kit.databinding.y0;
import in.swiggy.grouporder.states.r;
import io.ktor.http.n;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.b0;
import org.bouncycastle.asn1.q0;

/* JADX INFO: loaded from: classes8.dex */
public class d implements in.swiggy.android.dls.imageloading.f, in.swiggy.android.commonsui.ui.fragment.f, io.ktor.util.i, org.chromium.net.c, rx.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83178a;
    public Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f83178a = i2;
        this.b = obj;
    }

    public static d d(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (str.equals("DER")) {
            return new q0(byteArrayOutputStream, 0);
        }
        return str.equals("DL") ? new q0(byteArrayOutputStream, 1) : new d(byteArrayOutputStream, 6);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f83178a) {
            case 0:
                ((DigitalMenuTitleOfferItemV3) this.b).f83139d.setVisibility(8);
                break;
            default:
                y0 y0Var = ((in.swiggy.dls.do_component_kit.utils.f) this.b).u;
                y0Var.w.setBackground(null);
                View view = y0Var.y;
                view.getClass();
                view.setVisibility(8);
                break;
        }
    }

    @Override // io.ktor.util.i
    public Set a() {
        return ((io.ktor.util.j) in.swiggy.android.orderdetails.utils.b.p((n) this.b)).a();
    }

    @Override // io.ktor.util.i
    public void b(String str, Iterable iterable) {
        str.getClass();
        iterable.getClass();
        n nVar = (n) this.b;
        String strE = io.ktor.http.a.e(str, false);
        ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            str2.getClass();
            arrayList.add(io.ktor.http.a.e(str2, true));
        }
        nVar.b(strE, arrayList);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        ((r) this.b).f84580c.invoke();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        ((r) this.b).f84581d.invoke();
    }

    public q0 f() {
        return new q0((ByteArrayOutputStream) this.b, 0);
    }

    @Override // org.chromium.net.c
    public FileChannel g() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.b;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        com.facebook.appevents.h.g(parcelFileDescriptor, "Not a file: ");
        return null;
    }

    public d h() {
        return new q0((ByteArrayOutputStream) this.b, 1);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f83178a;
    }

    public void l(int i2) throws IOException {
        ((ByteArrayOutputStream) this.b).write(i2);
    }

    public void m(byte[] bArr, int i2, int i3) throws IOException {
        ((ByteArrayOutputStream) this.b).write(bArr, i2, i3);
    }

    public void n(Enumeration enumeration) {
        while (enumeration.hasMoreElements()) {
            s(((org.bouncycastle.asn1.c) enumeration.nextElement()).c(), true);
        }
    }

    public void o(int i2, boolean z, byte[] bArr) {
        if (z) {
            l(i2);
        }
        q(bArr.length);
        m(bArr, 0, bArr.length);
    }

    public void p(int i2, boolean z, org.bouncycastle.asn1.c[] cVarArr) throws IOException {
        if (z) {
            l(i2);
        }
        l(128);
        for (org.bouncycastle.asn1.c cVar : cVarArr) {
            s(cVar.c(), true);
        }
        l(0);
        l(0);
    }

    public void q(int i2) throws IOException {
        if (i2 <= 127) {
            l((byte) i2);
            return;
        }
        int i3 = i2;
        int i4 = 1;
        while (true) {
            i3 >>>= 8;
            if (i3 == 0) {
                break;
            } else {
                i4++;
            }
        }
        l((byte) (i4 | 128));
        for (int i5 = (i4 - 1) * 8; i5 >= 0; i5 -= 8) {
            l((byte) (i2 >> i5));
        }
    }

    public void r(org.bouncycastle.asn1.i iVar) {
        s(iVar.c(), true);
    }

    @Override // rx.f
    public void request(long j2) {
        long j3;
        long j4;
        rx.internal.operators.d dVar = (rx.internal.operators.d) this.b;
        if (j2 > 0) {
            AtomicLong atomicLong = dVar.f90996k;
            do {
                j3 = atomicLong.get();
                j4 = j3 + j2;
                if (j4 < 0) {
                    j4 = Long.MAX_VALUE;
                }
            } while (!atomicLong.compareAndSet(j3, j4));
            dVar.h();
        }
    }

    public void s(org.bouncycastle.asn1.n nVar, boolean z) {
        nVar.i(this, z);
    }

    public void t(int i2, int i3, boolean z) throws IOException {
        if (z) {
            if (i3 < 31) {
                l(i2 | i3);
                return;
            }
            l(i2 | 31);
            if (i3 < 128) {
                l(i3);
                return;
            }
            byte[] bArr = new byte[5];
            int i4 = 4;
            bArr[4] = (byte) (i3 & 127);
            do {
                i3 >>= 7;
                i4--;
                bArr[i4] = (byte) ((i3 & 127) | 128);
            } while (i3 > 127);
            m(bArr, i4, 5 - i4);
        }
    }

    private final void i() {
    }

    private final void k() {
    }
}
