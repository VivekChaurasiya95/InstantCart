package app.rive.runtime.kotlin.core;

import com.android.volley.ParseError;
import com.android.volley.e;
import com.android.volley.h;
import com.android.volley.j;
import com.android.volley.l;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.widgetlist.menufooter.di.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0014"}, d2 = {"Lapp/rive/runtime/kotlin/core/BytesRequest;", "Lcom/android/volley/h;", "", "", PaymentConstants.URL, "Lkotlin/Function1;", "", "onResponse", "Lcom/android/volley/j;", "errorListener", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/android/volley/j;)V", "response", "deliverResponse", "([B)V", "Lcom/android/volley/e;", "Lcom/android/volley/l;", "parseNetworkResponse", "(Lcom/android/volley/e;)Lcom/android/volley/l;", "Lkotlin/jvm/functions/Function1;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BytesRequest extends h {
    public static final int $stable = 0;

    @NotNull
    private final Function1<byte[], Unit> onResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BytesRequest(@NotNull String str, @NotNull Function1<? super byte[], Unit> function1, @NotNull j jVar) {
        super(str, jVar);
        str.getClass();
        function1.getClass();
        jVar.getClass();
        this.onResponse = function1;
    }

    @Override // com.android.volley.h
    public void deliverResponse(@NotNull byte[] response) {
        response.getClass();
        this.onResponse.invoke(response);
    }

    @Override // com.android.volley.h
    @NotNull
    public l parseNetworkResponse(e response) {
        byte[] bArr;
        if (response != null) {
            try {
                bArr = response.f14897a;
            } catch (Exception e2) {
                return new l(new ParseError(e2));
            }
        } else {
            bArr = null;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new l(bArr, a.J(response));
    }
}
