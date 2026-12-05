package androidx.work.impl;

import android.app.Application;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.camera.core.impl.i0;
import androidx.compose.ui.node.c1;
import com.moengage.campaigns.core.internal.CampaignsCoreHandlerImpl;
import com.moengage.core.config.d1;
import com.moengage.core.config.f0;
import com.moengage.core.exceptions.ModuleMissingError;
import com.moengage.core.internal.model.DataClearRequestTriggerPoint;
import com.moengage.core.internal.model.initialisation.OperationBlocker;
import com.moengage.core.internal.model.logging.RemoteLogSource;
import com.moengage.core.internal.model.storage.SharedPrefState;
import com.moengage.core.internal.model.storage.StorageEncryptionState;
import com.moengage.core.internal.push.PushManager;
import com.moengage.core.internal.push.base.PushBaseHandler;
import com.moengage.core.internal.push.fcm.FcmHandler;
import com.moengage.core.internal.push.pushamp.PushAmpHandler;
import com.moengage.core.internal.push.pushkit.PushKitHandler;
import com.moengage.core.model.IntegrationPartner;
import com.moengage.core.model.environment.MoEngageEnvironment;
import com.moengage.sdk.debugger.internal.SDKDebuggerHandlerImpl;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12605a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12608e;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f12605a = i2;
        this.b = obj;
        this.f12606c = obj2;
        this.f12607d = obj3;
        this.f12608e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x0211  */
    /* JADX WARN: Code duplicated, block: B:115:0x0256 A[Catch: all -> 0x0272, TRY_LEAVE, TryCatch #2 {all -> 0x0272, blocks: (B:113:0x0252, B:115:0x0256), top: B:276:0x0252, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0274 A[Catch: all -> 0x0270, DONT_GENERATE, TryCatch #0 {all -> 0x0270, blocks: (B:111:0x0247, B:112:0x0251, B:116:0x026e, B:122:0x0274, B:124:0x0276, B:125:0x0277, B:113:0x0252, B:115:0x0256), top: B:273:0x0247, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02a7 A[Catch: all -> 0x02c8, TryCatch #6 {all -> 0x02c8, blocks: (B:127:0x0282, B:128:0x02a1, B:130:0x02a7, B:132:0x02c0), top: B:283:0x0282 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0324 A[Catch: all -> 0x044e, TryCatch #11 {all -> 0x044e, blocks: (B:137:0x02e1, B:139:0x0324, B:140:0x0328, B:142:0x0338, B:144:0x033e, B:157:0x0358), top: B:292:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0338 A[Catch: all -> 0x044e, TryCatch #11 {all -> 0x044e, blocks: (B:137:0x02e1, B:139:0x0324, B:140:0x0328, B:142:0x0338, B:144:0x033e, B:157:0x0358), top: B:292:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x033d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0342  */
    /* JADX WARN: Code duplicated, block: B:147:0x0344  */
    /* JADX WARN: Code duplicated, block: B:150:0x0349 A[Catch: all -> 0x034e, TRY_ENTER, TryCatch #10 {all -> 0x034e, blocks: (B:150:0x0349, B:154:0x0350), top: B:290:0x0347 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0350 A[Catch: all -> 0x034e, TRY_LEAVE, TryCatch #10 {all -> 0x034e, blocks: (B:150:0x0349, B:154:0x0350), top: B:290:0x0347 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x03ab A[Catch: all -> 0x03a4, TryCatch #4 {all -> 0x03a4, blocks: (B:161:0x0383, B:164:0x038a, B:176:0x040e, B:180:0x041d, B:182:0x0429, B:184:0x042e, B:183:0x042c, B:179:0x041b, B:168:0x03ab, B:170:0x03af, B:173:0x03ec, B:175:0x03f0), top: B:279:0x0383 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x03e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x03ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x041a  */
    /* JADX WARN: Code duplicated, block: B:179:0x041b A[Catch: all -> 0x03a4, TryCatch #4 {all -> 0x03a4, blocks: (B:161:0x0383, B:164:0x038a, B:176:0x040e, B:180:0x041d, B:182:0x0429, B:184:0x042e, B:183:0x042c, B:179:0x041b, B:168:0x03ab, B:170:0x03af, B:173:0x03ec, B:175:0x03f0), top: B:279:0x0383 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0429 A[Catch: all -> 0x03a4, TryCatch #4 {all -> 0x03a4, blocks: (B:161:0x0383, B:164:0x038a, B:176:0x040e, B:180:0x041d, B:182:0x0429, B:184:0x042e, B:183:0x042c, B:179:0x041b, B:168:0x03ab, B:170:0x03af, B:173:0x03ec, B:175:0x03f0), top: B:279:0x0383 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x042c A[Catch: all -> 0x03a4, TryCatch #4 {all -> 0x03a4, blocks: (B:161:0x0383, B:164:0x038a, B:176:0x040e, B:180:0x041d, B:182:0x0429, B:184:0x042e, B:183:0x042c, B:179:0x041b, B:168:0x03ab, B:170:0x03af, B:173:0x03ec, B:175:0x03f0), top: B:279:0x0383 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0493 A[LOOP:1: B:192:0x048d->B:194:0x0493, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:199:0x04d9 A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0510 A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:205:0x052e A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0599 A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:233:0x05a6 A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:236:0x05ad A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:239:0x05b8 A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:240:0x05ce A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:242:0x05d4 A[Catch: all -> 0x052a, TryCatch #8 {all -> 0x052a, blocks: (B:196:0x04ab, B:200:0x04dd, B:202:0x0510, B:205:0x052e, B:228:0x0563, B:208:0x053e, B:210:0x0542, B:214:0x0549, B:220:0x0554, B:224:0x055b, B:229:0x057c, B:231:0x0599, B:233:0x05a6, B:234:0x05a9, B:236:0x05ad, B:237:0x05b0, B:239:0x05b8, B:240:0x05ce, B:241:0x05d3, B:242:0x05d4, B:243:0x05d9, B:199:0x04d9), top: B:287:0x04ab }] */
    /* JADX WARN: Code duplicated, block: B:248:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:250:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:251:0x0601  */
    /* JADX WARN: Code duplicated, block: B:274:0x0681 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x02a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0196  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ba  */
    private final void a() {
        boolean z;
        boolean z2;
        d1 d1VarG;
        boolean z3;
        ModuleMissingError moduleMissingError;
        IntegrationPartner integrationPartner;
        int i2;
        boolean zX;
        ModuleMissingError moduleMissingError2;
        com.moengage.core.internal.debugger.crashtracker.d dVar;
        MoEngageEnvironment moEngageEnvironmentValueOf;
        com.moengage.core.internal.repository.local.j jVar;
        Context applicationContext;
        com.moengage.core.internal.repository.local.j jVar2;
        Throwable th;
        com.moengage.core.internal.state.b bVarW;
        Iterator it;
        com.google.android.material.shape.e eVar;
        com.moengage.core.config.c0 c0Var;
        String str;
        c1 c1Var;
        com.moengage.core.internal.model.t tVar;
        com.moengage.core.internal.initialisation.d dVar2;
        String string;
        MoEngageEnvironment moEngageEnvironment;
        MoEngageEnvironment moEngageEnvironment2;
        PushBaseHandler pushBaseHandler;
        PushAmpHandler pushAmpHandler;
        String strConcat;
        int iOrdinal;
        SharedPreferences sharedPreferences;
        StorageEncryptionState storageEncryptionState;
        String string2;
        SharedPrefState sharedPrefStateValueOf;
        StorageEncryptionState storageEncryptionState2;
        boolean z4;
        SharedPrefState sharedPrefState;
        boolean z5;
        SharedPrefState sharedPrefState2;
        JobScheduler jobScheduler;
        String packageName;
        com.moengage.core.internal.initialisation.i iVar = (com.moengage.core.internal.initialisation.i) this.b;
        Context context = (Context) this.f12606c;
        com.moengage.core.internal.model.t tVar2 = (com.moengage.core.internal.model.t) this.f12607d;
        Application application = (Application) this.f12608e;
        int i3 = 29;
        int i4 = 1;
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(iVar, i3), 7);
            if (com.moengage.core.internal.rtt.a.f24562a.getF87262a() != null) {
                throw new ClassCastException();
            }
            int i5 = com.moengage.core.internal.inapp.a.f24128a;
            PushBaseHandler pushBaseHandler2 = PushManager.f24487a;
            if (pushBaseHandler2 != null) {
                pushBaseHandler2.setup(context, tVar2);
            }
            FcmHandler fcmHandler = PushManager.b;
            if (fcmHandler != null) {
                fcmHandler.setup(tVar2);
            }
            PushKitHandler pushKitHandler = (PushKitHandler) PushManager.f24488c.getF87262a();
            if (pushKitHandler != null) {
                pushKitHandler.setup(tVar2);
            }
            PushAmpHandler pushAmpHandler2 = com.moengage.core.internal.push.pushamp.a.f24489a;
            if (pushAmpHandler2 != null) {
                pushAmpHandler2.setup(context, tVar2);
            }
            com.moengage.core.internal.cards.a.a();
            if (com.moengage.core.internal.cards.ui.a.f24001a.getF87262a() != null) {
                throw new ClassCastException();
            }
            if (com.moengage.core.internal.location.a.f24171a.getF87262a() != null) {
                throw new ClassCastException();
            }
            Lazy lazy = com.moengage.core.internal.campaignscore.b.f23999a;
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.campaignscore.a(1), 7);
            CampaignsCoreHandlerImpl campaignsCoreHandlerImpl = (CampaignsCoreHandlerImpl) com.moengage.core.internal.campaignscore.b.f23999a.getF87262a();
            if (campaignsCoreHandlerImpl != null) {
                campaignsCoreHandlerImpl.setup(context, tVar2);
            }
            int i6 = com.moengage.core.internal.inbox.a.f24129a;
            if (com.moengage.core.internal.inbox.ui.a.f24130a.getF87262a() != null) {
                throw new ClassCastException();
            }
            SDKDebuggerHandlerImpl sDKDebuggerHandlerImpl = (SDKDebuggerHandlerImpl) com.moengage.core.internal.debugger.b.f24072a.getF87262a();
            if (sDKDebuggerHandlerImpl != null) {
                sDKDebuggerHandlerImpl.setup(tVar2);
            }
            if (com.moengage.core.internal.triggerevaluator.a.f24602a.getF87262a() != null) {
                throw new ClassCastException();
            }
            int i7 = 0;
            com.moengage.core.internal.initialisation.b bVar = new com.moengage.core.internal.initialisation.b(tVar2, 0);
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(bVar, 11), 7);
            f0 f0VarD = tVar2.b.d();
            f0VarD.getClass();
            com.moengage.core.config.c0 c0Var2 = f0VarD.f23936a;
            if (c0Var2.f23928a) {
                boolean zT = StringsKt.T(tVar2.f24462a.b ? c0Var2.b : c0Var2.f23929c);
                IllegalStateException illegalStateException = new IllegalStateException("Encryption Key can't be empty when the API Encryption is enabled");
                if (com.google.android.play.core.appupdate.b.f22620c && zT) {
                    com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(illegalStateException, 0));
                }
                ModuleMissingError moduleMissingError3 = new ModuleMissingError("API Encryption enabled but Security Module Missing");
                if (com.google.android.play.core.appupdate.b.f22620c && com.moengage.core.internal.security.a.c() == null) {
                    com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(moduleMissingError3, 0));
                }
                if (zT || com.moengage.core.internal.security.a.c() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = true;
            }
            com.moengage.core.config.z zVar = f0VarD.b;
            boolean z6 = zVar.b;
            boolean z7 = zVar.f23983a;
            try {
                if (!z6 || z7) {
                    if (z7 && com.moengage.core.internal.security.a.c() == null) {
                        in.swiggy.android.network.interceptors.v.H(new ModuleMissingError("JWT Authorization enabled but Security Module Missing"));
                    } else {
                        z2 = true;
                    }
                    if (z && z2) {
                        d1VarG = tVar2.b.g();
                        d1VarG.getClass();
                        if (d1VarG.f23932a.f23923a || com.moengage.core.internal.security.a.c() != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        moduleMissingError = new ModuleMissingError("Security Module is missing. Cannot enable Storage Encryption.");
                        if (com.google.android.play.core.appupdate.b.f22620c && !z3) {
                            com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(moduleMissingError, 0));
                        }
                        if (z3) {
                            integrationPartner = tVar2.b.f24141j;
                            if (integrationPartner == null) {
                                i2 = -1;
                            } else {
                                i2 = com.moengage.core.internal.initialisation.a.f24131a[integrationPartner.ordinal()];
                            }
                            if (i2 != 1) {
                                zX = new com.moengage.core.internal.utils.a(i7).x(new String[]{"com.moengage.mparticle.kits.MoEngageKit"});
                            } else if (i2 != 2) {
                                zX = true;
                            } else {
                                zX = new com.moengage.core.internal.utils.a(i7).x(new String[]{"com.segment.analytics.kotlin.destinations.moengage.MoEngageDestination"});
                            }
                            moduleMissingError2 = new ModuleMissingError("Integration artifact is missing for: " + integrationPartner);
                            if (com.google.android.play.core.appupdate.b.f22620c && !zX) {
                                com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(moduleMissingError2, 0));
                            }
                            if (zX) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 3, null, null, new com.moengage.core.internal.initialisation.g(iVar, 13), 6);
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 3, null, null, new com.moengage.core.internal.initialisation.g(iVar, 15), 6);
                                dVar = com.moengage.core.internal.debugger.crashtracker.d.f24077a;
                                moEngageEnvironmentValueOf = null;
                                try {
                                    Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.userattributes.f(18), 7);
                                    synchronized (dVar) {
                                        try {
                                            if (!com.moengage.core.internal.debugger.crashtracker.d.b) {
                                                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.userattributes.f(19), 7);
                                                Thread.setDefaultUncaughtExceptionHandler(new com.moengage.core.internal.debugger.crashtracker.b(context, Thread.getDefaultUncaughtExceptionHandler()));
                                                com.moengage.core.internal.debugger.crashtracker.d.b = true;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                                    com.moengage.firebase.a.q(1, th3, null, new com.moengage.core.internal.data.userattributes.f(18), 4);
                                }
                                try {
                                    Lazy lazy4 = com.moengage.core.internal.logger.g.f24176c;
                                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.c(13), 7);
                                    jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                                    List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
                                    allPendingJobs.getClass();
                                    for (JobInfo jobInfo : allPendingJobs) {
                                        packageName = jobInfo.getService().getPackageName();
                                        packageName.getClass();
                                        if (kotlin.text.x.x(packageName, "com.moengage", false)) {
                                            jobScheduler.cancel(jobInfo.getId());
                                        }
                                    }
                                } catch (Throwable th4) {
                                    Lazy lazy5 = com.moengage.core.internal.logger.g.f24176c;
                                    com.moengage.firebase.a.q(1, th4, null, new com.moengage.core.internal.storage.c(13), 4);
                                }
                                applicationContext = context.getApplicationContext();
                                applicationContext.getClass();
                                jVar = new com.moengage.core.internal.repository.local.j(applicationContext, tVar2, 1);
                                try {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.d(jVar, 29), 7);
                                    String str2 = tVar2.f24462a.f24344a;
                                    ((com.moengage.core.internal.repository.a) com.moengage.core.internal.storage.h.b.getF87262a()).getClass();
                                    applicationContext.getClass();
                                    str2.getClass();
                                    StorageEncryptionState[] storageEncryptionStateArrValues = StorageEncryptionState.values();
                                    com.facebook.b bVarA = com.moengage.core.internal.storage.h.a(applicationContext);
                                    strConcat = "is_storage_encryption_enabled".concat(str2);
                                    iOrdinal = StorageEncryptionState.NON_ENCRYPTED.ordinal();
                                    sharedPreferences = bVarA.f16243a;
                                    if (sharedPreferences != null) {
                                        iOrdinal = sharedPreferences.getInt(strConcat, iOrdinal);
                                    }
                                    storageEncryptionState = storageEncryptionStateArrValues[iOrdinal];
                                    string2 = com.moengage.core.internal.storage.h.a(applicationContext).getString("core_moengage_pref_state".concat(str2), null);
                                    if (string2 != null) {
                                        sharedPrefStateValueOf = SharedPrefState.valueOf(string2);
                                    } else {
                                        sharedPrefStateValueOf = null;
                                    }
                                    storageEncryptionState2 = StorageEncryptionState.ENCRYPTED;
                                    if (storageEncryptionState == storageEncryptionState2) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (sharedPrefStateValueOf == null) {
                                        try {
                                            if (z4) {
                                                sharedPrefStateValueOf = SharedPrefState.ENCRYPTED_V1;
                                            } else {
                                                sharedPrefStateValueOf = SharedPrefState.NON_ENCRYPTED;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            jVar2 = jVar;
                                            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.core.internal.storage.c(jVar2, 4), 4);
                                        }
                                    }
                                    sharedPrefState = sharedPrefStateValueOf;
                                    z5 = tVar2.b.g().f23932a.f23923a;
                                    com.moengage.core.internal.logger.g gVarA = tVar2.a();
                                    try {
                                        com.moengage.core.internal.storage.b bVar2 = new com.moengage.core.internal.storage.b(jVar, storageEncryptionState, sharedPrefState, z5, 0);
                                        jVar2 = jVar;
                                        try {
                                            com.moengage.core.internal.logger.g.a(gVarA, 0, null, null, bVar2, 7);
                                            if (z5 && storageEncryptionState == storageEncryptionState2) {
                                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 0), 7);
                                                jVar2.o(applicationContext, tVar2, sharedPrefState);
                                            } else if (!z5 && storageEncryptionState == StorageEncryptionState.NON_ENCRYPTED) {
                                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 1), 7);
                                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(jVar2, 10), 7);
                                                new in.swiggy.android.widget.compact.item.v2.compose.factory.j(applicationContext, tVar2).B(SharedPrefState.NON_ENCRYPTED);
                                            } else if (z5 && storageEncryptionState == storageEncryptionState2 && sharedPrefState != SharedPrefState.ENCRYPTED_V2) {
                                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 2), 7);
                                                new in.swiggy.android.widget.compact.item.v2.compose.factory.j(applicationContext, tVar2).A(sharedPrefState);
                                            }
                                            if (tVar2.b.g().f23932a.f23923a) {
                                                storageEncryptionState2 = StorageEncryptionState.NON_ENCRYPTED;
                                            }
                                            if (tVar2.b.g().f23932a.f23923a) {
                                                sharedPrefState2 = SharedPrefState.ENCRYPTED_V2;
                                            } else {
                                                sharedPrefState2 = SharedPrefState.NON_ENCRYPTED;
                                            }
                                            jVar2.p(storageEncryptionState2, sharedPrefState2);
                                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 3), 7);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            th = th;
                                            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.core.internal.storage.c(jVar2, 4), 4);
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        jVar2 = jVar;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    jVar2 = jVar;
                                }
                                bVarW = com.bumptech.glide.e.w(tVar2);
                                Set set = bVarW.f24567c;
                                set.getClass();
                                com.moengage.core.internal.logger.g.a(bVarW.f24566a.a(), 0, null, null, new com.moengage.core.internal.repository.d(bVarW, 22), 7);
                                it = set.iterator();
                                while (it.hasNext()) {
                                    bVarW.a(context, (OperationBlocker) it.next());
                                }
                                com.moengage.core.internal.logger.m mVar = com.moengage.core.internal.logger.m.f24194a;
                                com.moengage.core.internal.logger.m.c(context, tVar2, RemoteLogSource.SDK_DEBUGGER);
                                eVar = new com.google.android.material.shape.e(29);
                                try {
                                    com.moengage.core.internal.logger.g gVarA2 = tVar2.a();
                                    dVar2 = tVar2.b;
                                    com.moengage.core.internal.logger.g.a(gVarA2, 0, null, null, new com.moengage.analytics.internal.a(eVar, tVar2, 6), 7);
                                    com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar2);
                                    string = ((com.moengage.core.internal.model.database.a) cVarF.b.f7781e).f24296a.getString("core_moengage_environment", null);
                                    if (string == null) {
                                        moEngageEnvironmentValueOf = MoEngageEnvironment.valueOf(string);
                                    }
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(5, eVar, moEngageEnvironmentValueOf), 7);
                                    MoEngageEnvironment moEngageEnvironment3 = dVar2.b().f23978a;
                                    moEngageEnvironment3.getClass();
                                    ((com.moengage.core.internal.model.database.a) cVarF.b.f7781e).f24296a.putString("core_moengage_environment", moEngageEnvironment3.name());
                                    if (moEngageEnvironmentValueOf == null) {
                                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(eVar, 12), 7);
                                    } else {
                                        moEngageEnvironment = dVar2.b().f23978a;
                                        boolean zP = com.moengage.core.internal.utils.d.p(context);
                                        moEngageEnvironment.getClass();
                                        if (moEngageEnvironmentValueOf == moEngageEnvironment || ((moEngageEnvironmentValueOf == (moEngageEnvironment2 = MoEngageEnvironment.DEFAULT) && moEngageEnvironment == MoEngageEnvironment.LIVE && !zP) || ((moEngageEnvironmentValueOf == MoEngageEnvironment.LIVE && moEngageEnvironment == moEngageEnvironment2 && !zP) || ((moEngageEnvironmentValueOf == moEngageEnvironment2 && moEngageEnvironment == MoEngageEnvironment.TEST && zP) || (moEngageEnvironmentValueOf == MoEngageEnvironment.TEST && moEngageEnvironment == moEngageEnvironment2 && zP))))) {
                                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(eVar, 13), 7);
                                        } else {
                                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(eVar, 14), 7);
                                            com.moengage.core.internal.cards.a.a();
                                            if (com.moengage.core.internal.location.a.f24171a.getF87262a() == null) {
                                                throw new ClassCastException();
                                            }
                                            int i8 = com.moengage.core.internal.inapp.a.f24128a;
                                            DataClearRequestTriggerPoint.ENVIRONMENT_SWITCH.getClass();
                                            int i9 = com.moengage.core.internal.inbox.a.f24129a;
                                            pushBaseHandler = PushManager.f24487a;
                                            if (pushBaseHandler != null) {
                                                pushBaseHandler.clearData(context, tVar2);
                                            }
                                            pushAmpHandler = com.moengage.core.internal.push.pushamp.a.f24489a;
                                            if (pushAmpHandler != null) {
                                                pushAmpHandler.clearData(context, tVar2);
                                            }
                                            if (com.moengage.core.internal.rtt.a.f24562a.getF87262a() == null) {
                                                throw new ClassCastException();
                                            }
                                            eVar.k(context, tVar2);
                                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(eVar, 15), 7);
                                        }
                                    }
                                } catch (Throwable th9) {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th9, null, new com.moengage.core.internal.featureusage.a(eVar, 16), 4);
                                }
                                c0Var = tVar2.b.d().f23936a;
                                if (c0Var.f23928a) {
                                    if (tVar2.f24462a.b) {
                                        str = c0Var.b;
                                    } else {
                                        str = c0Var.f23929c;
                                    }
                                    com.moengage.core.internal.repository.c cVarF2 = com.moengage.core.internal.h.f(context, tVar2);
                                    str.getClass();
                                    c1Var = cVarF2.b;
                                    tVar = (com.moengage.core.internal.model.t) c1Var.f7782f;
                                    try {
                                        Charset charset = Charsets.UTF_8;
                                        byte[] bytes = str.getBytes(charset);
                                        bytes.getClass();
                                        byte[] bArrDecode = Base64.decode(bytes, 0);
                                        bArrDecode.getClass();
                                        ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.putString("network_data_encryption_key", new String(bArrDecode, charset));
                                        f0 f0VarD2 = tVar.b.d();
                                        com.moengage.core.config.c0 c0Var3 = new com.moengage.core.config.c0(true, "", "");
                                        f0VarD2.getClass();
                                        f0VarD2.f23936a = c0Var3;
                                    } catch (Throwable th10) {
                                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th10, null, new com.moengage.core.internal.repository.local.e(c1Var, 11), 4);
                                    }
                                }
                                com.google.android.play.core.integrity.d dVar3 = com.moengage.core.internal.featureusage.c.f24106e;
                                com.moengage.core.internal.featureusage.c cVarX = kotlin.jvm.internal.m.x(context, tVar2);
                                cVarX.f24107a.c().f(new androidx.core.content.res.j(cVarX, com.moengage.core.internal.global.a.a(context).f6494a, i4));
                                iVar.b(context, tVar2);
                                return;
                            }
                        }
                    }
                    application.getClass();
                    synchronized (kotlin.jvm.internal.q.a(com.moengage.core.internal.initialisation.b.class)) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(bVar, 7), 7);
                        com.moengage.core.internal.lifecycle.m.b(application);
                        com.moengage.core.internal.h.c(tVar2).c(application);
                        tVar2.c().b(new androidx.activity.compose.g(17, bVar, application));
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 3, null, null, new com.moengage.core.internal.debugger.crashtracker.a(bVar, 8), 6);
                    }
                    return;
                }
                in.swiggy.android.network.interceptors.v.H(new IllegalStateException("To enable JWT Authorization for all users, isJwtEnabled should be true in NetworkAuthorizationConfig"));
                synchronized (kotlin.jvm.internal.q.a(com.moengage.core.internal.initialisation.b.class)) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(bVar, 7), 7);
                    com.moengage.core.internal.lifecycle.m.b(application);
                    com.moengage.core.internal.h.c(tVar2).c(application);
                    tVar2.c().b(new androidx.activity.compose.g(17, bVar, application));
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 3, null, null, new com.moengage.core.internal.debugger.crashtracker.a(bVar, 8), 6);
                    return;
                }
            } catch (Throwable th11) {
                com.moengage.core.internal.logger.g.a(bVar.f24132a.a(), 1, th11, null, new com.moengage.core.internal.debugger.crashtracker.a(bVar, 9), 4);
                return;
            }
            z2 = false;
            if (z) {
                d1VarG = tVar2.b.g();
                d1VarG.getClass();
                if (d1VarG.f23932a.f23923a) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                moduleMissingError = new ModuleMissingError("Security Module is missing. Cannot enable Storage Encryption.");
                if (com.google.android.play.core.appupdate.b.f22620c) {
                    com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(moduleMissingError, 0));
                }
                if (z3) {
                    integrationPartner = tVar2.b.f24141j;
                    if (integrationPartner == null) {
                        i2 = -1;
                    } else {
                        i2 = com.moengage.core.internal.initialisation.a.f24131a[integrationPartner.ordinal()];
                    }
                    if (i2 != 1) {
                        zX = new com.moengage.core.internal.utils.a(i7).x(new String[]{"com.moengage.mparticle.kits.MoEngageKit"});
                    } else if (i2 != 2) {
                        zX = true;
                    } else {
                        zX = new com.moengage.core.internal.utils.a(i7).x(new String[]{"com.segment.analytics.kotlin.destinations.moengage.MoEngageDestination"});
                    }
                    moduleMissingError2 = new ModuleMissingError("Integration artifact is missing for: " + integrationPartner);
                    if (com.google.android.play.core.appupdate.b.f22620c) {
                        com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(moduleMissingError2, 0));
                    }
                    if (zX) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 3, null, null, new com.moengage.core.internal.initialisation.g(iVar, 13), 6);
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 3, null, null, new com.moengage.core.internal.initialisation.g(iVar, 15), 6);
                        dVar = com.moengage.core.internal.debugger.crashtracker.d.f24077a;
                        moEngageEnvironmentValueOf = null;
                        Lazy lazy6 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.userattributes.f(18), 7);
                        synchronized (dVar) {
                            if (!com.moengage.core.internal.debugger.crashtracker.d.b) {
                                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.userattributes.f(19), 7);
                                Thread.setDefaultUncaughtExceptionHandler(new com.moengage.core.internal.debugger.crashtracker.b(context, Thread.getDefaultUncaughtExceptionHandler()));
                                com.moengage.core.internal.debugger.crashtracker.d.b = true;
                            }
                            Lazy lazy7 = com.moengage.core.internal.logger.g.f24176c;
                            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.c(13), 7);
                            jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                            List<JobInfo> allPendingJobs2 = jobScheduler.getAllPendingJobs();
                            allPendingJobs2.getClass();
                            while (r9.hasNext()) {
                                packageName = jobInfo.getService().getPackageName();
                                packageName.getClass();
                                if (kotlin.text.x.x(packageName, "com.moengage", false)) {
                                    jobScheduler.cancel(jobInfo.getId());
                                }
                            }
                            applicationContext = context.getApplicationContext();
                            applicationContext.getClass();
                            jVar = new com.moengage.core.internal.repository.local.j(applicationContext, tVar2, 1);
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.repository.d(jVar, 29), 7);
                            String str3 = tVar2.f24462a.f24344a;
                            ((com.moengage.core.internal.repository.a) com.moengage.core.internal.storage.h.b.getF87262a()).getClass();
                            applicationContext.getClass();
                            str3.getClass();
                            StorageEncryptionState[] storageEncryptionStateArrValues2 = StorageEncryptionState.values();
                            com.facebook.b bVarA2 = com.moengage.core.internal.storage.h.a(applicationContext);
                            strConcat = "is_storage_encryption_enabled".concat(str3);
                            iOrdinal = StorageEncryptionState.NON_ENCRYPTED.ordinal();
                            sharedPreferences = bVarA2.f16243a;
                            if (sharedPreferences != null) {
                                iOrdinal = sharedPreferences.getInt(strConcat, iOrdinal);
                            }
                            storageEncryptionState = storageEncryptionStateArrValues2[iOrdinal];
                            string2 = com.moengage.core.internal.storage.h.a(applicationContext).getString("core_moengage_pref_state".concat(str3), null);
                            if (string2 != null) {
                                sharedPrefStateValueOf = SharedPrefState.valueOf(string2);
                            } else {
                                sharedPrefStateValueOf = null;
                            }
                            storageEncryptionState2 = StorageEncryptionState.ENCRYPTED;
                            if (storageEncryptionState == storageEncryptionState2) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (sharedPrefStateValueOf == null) {
                                if (z4) {
                                    sharedPrefStateValueOf = SharedPrefState.ENCRYPTED_V1;
                                } else {
                                    sharedPrefStateValueOf = SharedPrefState.NON_ENCRYPTED;
                                }
                            }
                            sharedPrefState = sharedPrefStateValueOf;
                            z5 = tVar2.b.g().f23932a.f23923a;
                            com.moengage.core.internal.logger.g gVarA3 = tVar2.a();
                            com.moengage.core.internal.storage.b bVar3 = new com.moengage.core.internal.storage.b(jVar, storageEncryptionState, sharedPrefState, z5, 0);
                            jVar2 = jVar;
                            com.moengage.core.internal.logger.g.a(gVarA3, 0, null, null, bVar3, 7);
                            if (z5) {
                                if (!z5) {
                                    if (z5) {
                                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 2), 7);
                                        new in.swiggy.android.widget.compact.item.v2.compose.factory.j(applicationContext, tVar2).A(sharedPrefState);
                                    }
                                } else if (z5) {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 2), 7);
                                    new in.swiggy.android.widget.compact.item.v2.compose.factory.j(applicationContext, tVar2).A(sharedPrefState);
                                }
                            } else if (!z5) {
                                if (z5) {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 2), 7);
                                    new in.swiggy.android.widget.compact.item.v2.compose.factory.j(applicationContext, tVar2).A(sharedPrefState);
                                }
                            } else if (z5) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 2), 7);
                                new in.swiggy.android.widget.compact.item.v2.compose.factory.j(applicationContext, tVar2).A(sharedPrefState);
                            }
                            if (tVar2.b.g().f23932a.f23923a) {
                                storageEncryptionState2 = StorageEncryptionState.NON_ENCRYPTED;
                            }
                            if (tVar2.b.g().f23932a.f23923a) {
                                sharedPrefState2 = SharedPrefState.ENCRYPTED_V2;
                            } else {
                                sharedPrefState2 = SharedPrefState.NON_ENCRYPTED;
                            }
                            jVar2.p(storageEncryptionState2, sharedPrefState2);
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.storage.c(jVar2, 3), 7);
                            bVarW = com.bumptech.glide.e.w(tVar2);
                            Set set2 = bVarW.f24567c;
                            set2.getClass();
                            com.moengage.core.internal.logger.g.a(bVarW.f24566a.a(), 0, null, null, new com.moengage.core.internal.repository.d(bVarW, 22), 7);
                            it = set2.iterator();
                            while (it.hasNext()) {
                                bVarW.a(context, (OperationBlocker) it.next());
                            }
                            com.moengage.core.internal.logger.m mVar2 = com.moengage.core.internal.logger.m.f24194a;
                            com.moengage.core.internal.logger.m.c(context, tVar2, RemoteLogSource.SDK_DEBUGGER);
                            eVar = new com.google.android.material.shape.e(29);
                            com.moengage.core.internal.logger.g gVarA4 = tVar2.a();
                            dVar2 = tVar2.b;
                            com.moengage.core.internal.logger.g.a(gVarA4, 0, null, null, new com.moengage.analytics.internal.a(eVar, tVar2, 6), 7);
                            com.moengage.core.internal.repository.c cVarF3 = com.moengage.core.internal.h.f(context, tVar2);
                            string = ((com.moengage.core.internal.model.database.a) cVarF3.b.f7781e).f24296a.getString("core_moengage_environment", null);
                            if (string == null) {
                                moEngageEnvironmentValueOf = MoEngageEnvironment.valueOf(string);
                            }
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(5, eVar, moEngageEnvironmentValueOf), 7);
                            MoEngageEnvironment moEngageEnvironment4 = dVar2.b().f23978a;
                            moEngageEnvironment4.getClass();
                            ((com.moengage.core.internal.model.database.a) cVarF3.b.f7781e).f24296a.putString("core_moengage_environment", moEngageEnvironment4.name());
                            if (moEngageEnvironmentValueOf == null) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(eVar, 12), 7);
                            } else {
                                moEngageEnvironment = dVar2.b().f23978a;
                                boolean zP2 = com.moengage.core.internal.utils.d.p(context);
                                moEngageEnvironment.getClass();
                                if (moEngageEnvironmentValueOf == moEngageEnvironment) {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(eVar, 14), 7);
                                    com.moengage.core.internal.cards.a.a();
                                    if (com.moengage.core.internal.location.a.f24171a.getF87262a() == null) {
                                        throw new ClassCastException();
                                    }
                                    int i10 = com.moengage.core.internal.inapp.a.f24128a;
                                    DataClearRequestTriggerPoint.ENVIRONMENT_SWITCH.getClass();
                                    int i11 = com.moengage.core.internal.inbox.a.f24129a;
                                    pushBaseHandler = PushManager.f24487a;
                                    if (pushBaseHandler != null) {
                                        pushBaseHandler.clearData(context, tVar2);
                                    }
                                    pushAmpHandler = com.moengage.core.internal.push.pushamp.a.f24489a;
                                    if (pushAmpHandler != null) {
                                        pushAmpHandler.clearData(context, tVar2);
                                    }
                                    if (com.moengage.core.internal.rtt.a.f24562a.getF87262a() == null) {
                                        throw new ClassCastException();
                                    }
                                    eVar.k(context, tVar2);
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(eVar, 15), 7);
                                }
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(eVar, 13), 7);
                            }
                            c0Var = tVar2.b.d().f23936a;
                            if (c0Var.f23928a) {
                                if (tVar2.f24462a.b) {
                                    str = c0Var.b;
                                } else {
                                    str = c0Var.f23929c;
                                }
                                com.moengage.core.internal.repository.c cVarF4 = com.moengage.core.internal.h.f(context, tVar2);
                                str.getClass();
                                c1Var = cVarF4.b;
                                tVar = (com.moengage.core.internal.model.t) c1Var.f7782f;
                                Charset charset2 = Charsets.UTF_8;
                                byte[] bytes2 = str.getBytes(charset2);
                                bytes2.getClass();
                                byte[] bArrDecode2 = Base64.decode(bytes2, 0);
                                bArrDecode2.getClass();
                                ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.putString("network_data_encryption_key", new String(bArrDecode2, charset2));
                                f0 f0VarD3 = tVar.b.d();
                                com.moengage.core.config.c0 c0Var4 = new com.moengage.core.config.c0(true, "", "");
                                f0VarD3.getClass();
                                f0VarD3.f23936a = c0Var4;
                            }
                            com.google.android.play.core.integrity.d dVar4 = com.moengage.core.internal.featureusage.c.f24106e;
                            com.moengage.core.internal.featureusage.c cVarX2 = kotlin.jvm.internal.m.x(context, tVar2);
                            cVarX2.f24107a.c().f(new androidx.core.content.res.j(cVarX2, com.moengage.core.internal.global.a.a(context).f6494a, i4));
                            iVar.b(context, tVar2);
                            return;
                        }
                    }
                }
            }
            application.getClass();
        } catch (Throwable th12) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th12, null, new com.moengage.core.internal.featureusage.a(iVar, i3), 4);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f12605a;
        Object obj = this.f12608e;
        Object obj2 = this.f12607d;
        Object obj3 = this.f12606c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                List list = (List) obj4;
                androidx.work.impl.model.k kVar = (androidx.work.impl.model.k) obj3;
                androidx.work.b bVar = (androidx.work.b) obj2;
                WorkDatabase workDatabase = (WorkDatabase) obj;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((g) it.next()).a(kVar.f12632a);
                }
                j.b(bVar, workDatabase, list);
                break;
            case 1:
                com.google.android.datatransport.runtime.scheduling.a aVar = (com.google.android.datatransport.runtime.scheduling.a) obj4;
                com.google.android.datatransport.runtime.j jVar = (com.google.android.datatransport.runtime.j) obj3;
                String str = jVar.f16750a;
                com.google.android.datatransport.h hVar = (com.google.android.datatransport.h) obj2;
                com.google.android.datatransport.runtime.i iVar = (com.google.android.datatransport.runtime.i) obj;
                aVar.getClass();
                Logger logger = com.google.android.datatransport.runtime.scheduling.a.f16774f;
                try {
                    com.google.android.datatransport.runtime.backends.g gVarA = aVar.f16776c.a(str);
                    if (gVarA == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        hVar.a(new IllegalArgumentException(str2));
                    } else {
                        aVar.f16778e.r(new i0(4, aVar, jVar, ((com.google.android.datatransport.cct.c) gVarA).a(iVar)));
                        hVar.a(null);
                    }
                } catch (Exception e2) {
                    logger.warning("Error scheduling event " + e2.getMessage());
                    hVar.a(e2);
                    return;
                }
                break;
            case 2:
                com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) obj4;
                com.google.android.play.core.integrity.d dVar = com.moengage.analytics.internal.b.b;
                tVar.getClass();
                ((com.moengage.analytics.internal.b) com.moengage.analytics.internal.b.b.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, 0))).a((Context) obj3, (String) obj2, (androidx.compose.ui.graphics.layer.a) obj);
                break;
            case 3:
                a();
                break;
            default:
                com.moengage.firebase.internal.b bVar2 = (com.moengage.firebase.internal.b) obj4;
                com.moengage.core.internal.model.t tVar2 = bVar2.f24616a;
                String str3 = (String) obj3;
                Context context = (Context) obj2;
                String str4 = (String) obj;
                try {
                    if (com.bumptech.glide.e.L(tVar2) && !tVar2.b.i().f23957a && !StringsKt.T(str3)) {
                        bVar2.a(context, str3, str4);
                    }
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.core.internal.storage.c(bVar2, 25), 4);
                }
                break;
        }
    }
}
