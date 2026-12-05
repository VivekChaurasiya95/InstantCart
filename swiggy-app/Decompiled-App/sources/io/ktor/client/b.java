package io.ktor.client;

import androidx.work.impl.model.p;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import io.ktor.client.engine.f;
import io.ktor.http.r;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.z;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.l;
import kotlinx.datetime.format.Padding;
import kotlinx.datetime.format.g0;
import kotlinx.datetime.format.i;
import kotlinx.datetime.format.j0;
import kotlinx.datetime.format.m;
import kotlinx.datetime.format.w;
import kotlinx.datetime.internal.format.h;
import okhttp3.OkHttpClient;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85800a;

    public /* synthetic */ b(a0 a0Var) {
        this.f85800a = 7;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.f85800a) {
            case 0:
                ((f) obj).getClass();
                return Unit.f87273a;
            case 1:
                obj.getClass();
                return Unit.f87273a;
            case 2:
                OkHttpClient.Builder builder = (OkHttpClient.Builder) obj;
                builder.getClass();
                builder.followRedirects(false);
                builder.followSslRedirects(false);
                builder.retryOnConnectionFailure(true);
                return Unit.f87273a;
            case 3:
                ((OkHttpClient) obj).getClass();
                return Unit.f87273a;
            case 4:
                Pair pair = (Pair) obj;
                pair.getClass();
                String str = (String) pair.f87263a;
                Object obj2 = pair.b;
                if (obj2 == null) {
                    return str;
                }
                return str + '=' + String.valueOf(obj2);
            case 5:
                CharSequence charSequence = (CharSequence) obj;
                charSequence.getClass();
                return Integer.valueOf(charSequence.length());
            case 6:
                r rVar = (r) obj;
                rVar.getClass();
                return Integer.valueOf(rVar.f86213a.length());
            case 7:
                KTypeProjection kTypeProjection = (KTypeProjection) obj;
                kTypeProjection.getClass();
                KVariance kVariance = kTypeProjection.f87502a;
                if (kVariance == null) {
                    return ComposeSessionReplayConstants.Masking.MASK_CHARACTER;
                }
                l lVar = kTypeProjection.b;
                a0 a0Var = lVar instanceof a0 ? (a0) lVar : null;
                String strD = a0Var != null ? a0Var.d(true) : String.valueOf(lVar);
                int i2 = z.f87466a[kVariance.ordinal()];
                if (i2 == 1) {
                    return strD;
                }
                if (i2 == 2) {
                    return "in ".concat(strD);
                }
                if (i2 == 3) {
                    return "out ".concat(strD);
                }
                p.j();
                return null;
            case 8:
                Iterable iterable = (Iterable) obj;
                iterable.getClass();
                return iterable.iterator();
            case 9:
                return Boolean.valueOf(obj == null);
            case 10:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 11:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 12:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 13:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 14:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 15:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                w wVar = (w) obj;
                wVar.getClass();
                com.bumptech.glide.f.i(wVar, 't');
                return Unit.f87273a;
            case 17:
                w wVar2 = (w) obj;
                wVar2.getClass();
                com.bumptech.glide.f.i(wVar2, 'T');
                return Unit.f87273a;
            case 18:
                ((i) obj).getClass();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                i iVar = (i) obj;
                iVar.getClass();
                com.bumptech.glide.f.i(iVar, ':');
                Padding padding = Padding.ZERO;
                padding.getClass();
                ((kotlinx.datetime.format.d) iVar).g(new kotlinx.datetime.internal.format.c(new g0(padding)));
                com.bumptech.glide.f.E(iVar, "", new b(20));
                return Unit.f87273a;
            case 20:
                i iVar2 = (i) obj;
                iVar2.getClass();
                com.bumptech.glide.f.i(iVar2, FilenameUtils.EXTENSION_SEPARATOR);
                ((kotlinx.datetime.format.d) iVar2).g(new kotlinx.datetime.internal.format.c(new m()));
                return Unit.f87273a;
            case 21:
                j0 j0Var = (j0) obj;
                j0Var.getClass();
                j0.k(j0Var);
                return Unit.f87273a;
            case 22:
                j0 j0Var2 = (j0) obj;
                j0Var2.getClass();
                j0.j(j0Var2);
                com.bumptech.glide.f.E(j0Var2, "", new b(21));
                return Unit.f87273a;
            case 23:
                j0 j0Var3 = (j0) obj;
                j0Var3.getClass();
                com.bumptech.glide.f.i(j0Var3, ':');
                j0.k(j0Var3);
                return Unit.f87273a;
            case 24:
                j0 j0Var4 = (j0) obj;
                j0Var4.getClass();
                j0Var4.b().d(new h("z"));
                return Unit.f87273a;
            case 25:
                j0 j0Var5 = (j0) obj;
                j0Var5.getClass();
                com.bumptech.glide.f.E(j0Var5, "Z", new b(28));
                return Unit.f87273a;
            case 26:
                j0 j0Var6 = (j0) obj;
                j0Var6.getClass();
                j0Var6.b().d(new h("z"));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                j0 j0Var7 = (j0) obj;
                j0Var7.getClass();
                com.bumptech.glide.f.E(j0Var7, "Z", new b(29));
                return Unit.f87273a;
            case 28:
                j0 j0Var8 = (j0) obj;
                j0Var8.getClass();
                j0.i(j0Var8);
                com.bumptech.glide.f.i(j0Var8, ':');
                j0.j(j0Var8);
                com.bumptech.glide.f.E(j0Var8, "", new b(23));
                return Unit.f87273a;
            default:
                j0 j0Var9 = (j0) obj;
                j0Var9.getClass();
                j0.i(j0Var9);
                com.bumptech.glide.f.E(j0Var9, "", new b(22));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(int i2) {
        this.f85800a = i2;
    }
}
