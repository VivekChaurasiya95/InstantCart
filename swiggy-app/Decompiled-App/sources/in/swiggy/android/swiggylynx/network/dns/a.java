package in.swiggy.android.swiggylynx.network.dns;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import kotlin.text.Charsets;
import org.jsoup.nodes.g;
import org.jsoup.nodes.i;
import org.jsoup.nodes.n;
import org.jsoup.parser.f;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(Context context, byte[] bArr) throws IOException {
        f fVar;
        context.getClass();
        StringReader stringReader = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (b.b == null) {
            InputStream inputStreamOpen = context.getAssets().open("interceptheader.html");
            inputStreamOpen.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i2 = inputStreamOpen.read(bArr2);
                if (i2 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, i2);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            b.b = byteArray != null ? new String(byteArray, Charsets.UTF_8) : null;
        }
        String str = new String(bArr, Charsets.UTF_8);
        org.jsoup.parser.b bVar = new org.jsoup.parser.b();
        bVar.r(new StringReader(str), "", new f(bVar));
        bVar.e();
        org.jsoup.parser.a aVar = bVar.b;
        StringReader stringReader2 = aVar.b;
        if (stringReader2 != null) {
            try {
                stringReader2.close();
            } catch (IOException unused) {
            } finally {
                aVar.b = null;
                aVar.f90291a = null;
                aVar.f90297h = null;
            }
        }
        bVar.b = null;
        bVar.f90358c = null;
        bVar.f90360e = null;
        g gVar = bVar.f90359d;
        gVar.f90276i.f90273e = true;
        coil3.network.g.K("head");
        org.jsoup.select.e eVar = new org.jsoup.select.e(org.jsoup.internal.a.b("head"));
        Elements elements = new Elements();
        coil3.svg.internal.a.Y(new in.swiggy.android.searchresults.guidedsearch.d(gVar, elements, eVar), gVar);
        if (elements.size() > 0) {
            i iVar = elements.get(0);
            String str2 = b.b;
            iVar.getClass();
            coil3.network.g.M(str2);
            n nVarX = iVar.x();
            g gVar2 = nVarX instanceof g ? (g) nVarX : null;
            if (gVar2 == null || (fVar = gVar2.f90277j) == null) {
                fVar = new f(new org.jsoup.parser.b());
            }
            iVar.b(0, (n[]) fVar.a(str2, iVar, iVar.f()).toArray(new n[0]));
        }
        return gVar.q();
    }
}
