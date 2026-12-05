package com.amazon.android.apay.commonlibrary.instrumentationlib.utils;

import android.content.Context;
import androidx.work.ExistingWorkPolicy;
import androidx.work.impl.q;
import androidx.work.t;
import androidx.work.u;
import com.amazon.android.apay.commonlibrary.instrumentationlib.worker.SecurityProviderWorker;
import com.amazon.android.apay.commonlibrary.interfaces.model.ClientSdkData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final C0024a b = new C0024a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14664a;

    /* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.instrumentationlib.utils.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/utils/SessionIdProvider$Companion;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/utils/SingletonHolder;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/utils/SessionIdProvider;", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;", "()V", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class C0024a extends SingletonHolder<a, ClientSdkData> {

        /* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.instrumentationlib.utils.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public /* synthetic */ class C0025a extends FunctionReferenceImpl implements Function1<ClientSdkData, a> {
            public static final C0025a b = new C0025a();

            public C0025a() {
                super(1, a.class, "<init>", "<init>(Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ClientSdkData clientSdkData = (ClientSdkData) obj;
                clientSdkData.getClass();
                return new a(clientSdkData);
            }
        }

        public C0024a() {
            super(C0025a.b);
        }
    }

    public a(ClientSdkData clientSdkData) {
        clientSdkData.getClass();
        this.f14664a = androidx.compose.ui.unit.a.g();
        Context b2 = clientSdkData.getB();
        b2.getClass();
        q qVarE = q.e(b2);
        qVarE.getClass();
        qVarE.c("GooglePlayServicesSecurityProviderWorker", ExistingWorkPolicy.REPLACE, (u) new t(SecurityProviderWorker.class).b());
    }
}
