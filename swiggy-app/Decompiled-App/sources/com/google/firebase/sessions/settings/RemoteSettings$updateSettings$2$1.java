package com.google.firebase.sessions.settings;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;"}, k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@c(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {125, 128, 131, 133, 134, 136}, m = "invokeSuspend")
@Instrumented
public final class RemoteSettings$updateSettings$2$1 extends SuspendLambda implements Function2<JSONObject, d<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RemoteSettings this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteSettings$updateSettings$2$1(RemoteSettings remoteSettings, d<? super RemoteSettings$updateSettings$2$1> dVar) {
        super(2, dVar);
        this.this$0 = remoteSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this.this$0, dVar);
        remoteSettings$updateSettings$2$1.L$0 = obj;
        return remoteSettings$updateSettings$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(@NotNull JSONObject jSONObject, d<? super Unit> dVar) {
        return ((RemoteSettings$updateSettings$2$1) create(jSONObject, dVar)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0111 A[PHI: r0 r1
  0x0111: PHI (r0v9 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r0v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r0v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r0v11 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:44:0x00f4, B:46:0x010d, B:10:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0111: PHI (r1v11 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r1v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r1v6 kotlin.jvm.internal.Ref$ObjectRef)
  (r1v15 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:44:0x00f4, B:46:0x010d, B:10:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131 A[PHI: r0
  0x0131: PHI (r0v12 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r0v9 kotlin.jvm.internal.Ref$ObjectRef)
  (r0v9 kotlin.jvm.internal.Ref$ObjectRef)
  (r0v16 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:49:0x0115, B:51:0x012e, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0137  */
    /* JADX WARN: Code duplicated, block: B:59:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x0157  */
    /* JADX WARN: Code duplicated, block: B:64:0x0175  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014e, code lost:
    
        if (r13.updateSessionCacheDuration(r0, r12) == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0191, code lost:
    
        if (r13.updateSessionCacheUpdatedTime(r2, r12) == r4) goto L66;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws JSONException {
        Ref$ObjectRef ref$ObjectRef;
        Boolean bool;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        Ref$ObjectRef ref$ObjectRef5;
        SettingsCache settingsCache;
        Integer num;
        SettingsCache settingsCache2;
        Double d2;
        Unit unit;
        SettingsCache settingsCache3;
        Integer num2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (this.label) {
            case 0:
                l.b(obj);
                JSONObject jSONObject = (JSONObject) this.L$0;
                LogInstrumentation.d(RemoteSettings.TAG, "Fetched settings: " + jSONObject);
                Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
                ref$ObjectRef = new Ref$ObjectRef();
                Ref$ObjectRef ref$ObjectRef7 = new Ref$ObjectRef();
                if (jSONObject.has("app_quality")) {
                    Object obj2 = jSONObject.get("app_quality");
                    obj2.getClass();
                    JSONObject jSONObject2 = (JSONObject) obj2;
                    try {
                        bool = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            if (jSONObject2.has("sampling_rate")) {
                                ref$ObjectRef6.f87429a = (Double) jSONObject2.get("sampling_rate");
                            }
                            if (jSONObject2.has("session_timeout_seconds")) {
                                ref$ObjectRef.f87429a = (Integer) jSONObject2.get("session_timeout_seconds");
                            }
                            if (jSONObject2.has("cache_duration")) {
                                ref$ObjectRef7.f87429a = (Integer) jSONObject2.get("cache_duration");
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            LogInstrumentation.e(RemoteSettings.TAG, "Error parsing the configs remotely fetched: ", e);
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        bool = null;
                    }
                    break;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    SettingsCache settingsCache4 = this.this$0.getSettingsCache();
                    this.L$0 = ref$ObjectRef6;
                    this.L$1 = ref$ObjectRef;
                    this.L$2 = ref$ObjectRef7;
                    this.label = 1;
                    if (settingsCache4.updateSettingsEnabled(bool, this) != coroutineSingletons) {
                        ref$ObjectRef4 = ref$ObjectRef6;
                        ref$ObjectRef5 = ref$ObjectRef;
                        ref$ObjectRef3 = ref$ObjectRef7;
                        ref$ObjectRef = ref$ObjectRef5;
                        ref$ObjectRef2 = ref$ObjectRef4;
                        if (((Integer) ref$ObjectRef.f87429a) != null) {
                            settingsCache = this.this$0.getSettingsCache();
                            num = (Integer) ref$ObjectRef.f87429a;
                            this.L$0 = ref$ObjectRef2;
                            this.L$1 = ref$ObjectRef3;
                            this.L$2 = null;
                            this.label = 2;
                            if (settingsCache.updateSessionRestartTimeout(num, this) != coroutineSingletons) {
                                if (((Double) ref$ObjectRef2.f87429a) != null) {
                                    settingsCache2 = this.this$0.getSettingsCache();
                                    d2 = (Double) ref$ObjectRef2.f87429a;
                                    this.L$0 = ref$ObjectRef3;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 3;
                                    if (settingsCache2.updateSamplingRate(d2, this) != coroutineSingletons) {
                                        if (((Integer) ref$ObjectRef3.f87429a) != null) {
                                            unit = null;
                                            if (unit != null) {
                                                SettingsCache settingsCache5 = this.this$0.getSettingsCache();
                                                Long l2 = new Long(System.currentTimeMillis());
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 6;
                                            } else {
                                                settingsCache3 = this.this$0.getSettingsCache();
                                                num2 = new Integer(86400);
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 5;
                                                if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                                    SettingsCache settingsCache6 = this.this$0.getSettingsCache();
                                                    Long l3 = new Long(System.currentTimeMillis());
                                                    this.L$0 = null;
                                                    this.L$1 = null;
                                                    this.L$2 = null;
                                                    this.label = 6;
                                                }
                                            }
                                        } else {
                                            SettingsCache settingsCache7 = this.this$0.getSettingsCache();
                                            Integer num3 = (Integer) ref$ObjectRef3.f87429a;
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 4;
                                        }
                                    }
                                } else if (((Integer) ref$ObjectRef3.f87429a) != null) {
                                    unit = null;
                                    if (unit != null) {
                                        SettingsCache settingsCache8 = this.this$0.getSettingsCache();
                                        Long l4 = new Long(System.currentTimeMillis());
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    } else {
                                        settingsCache3 = this.this$0.getSettingsCache();
                                        num2 = new Integer(86400);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 5;
                                        if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                            SettingsCache settingsCache9 = this.this$0.getSettingsCache();
                                            Long l5 = new Long(System.currentTimeMillis());
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        }
                                    }
                                } else {
                                    SettingsCache settingsCache10 = this.this$0.getSettingsCache();
                                    Integer num4 = (Integer) ref$ObjectRef3.f87429a;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 4;
                                }
                            }
                        } else if (((Double) ref$ObjectRef2.f87429a) != null) {
                            settingsCache2 = this.this$0.getSettingsCache();
                            d2 = (Double) ref$ObjectRef2.f87429a;
                            this.L$0 = ref$ObjectRef3;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 3;
                            if (settingsCache2.updateSamplingRate(d2, this) != coroutineSingletons) {
                                if (((Integer) ref$ObjectRef3.f87429a) != null) {
                                    unit = null;
                                    if (unit != null) {
                                        SettingsCache settingsCache11 = this.this$0.getSettingsCache();
                                        Long l6 = new Long(System.currentTimeMillis());
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    } else {
                                        settingsCache3 = this.this$0.getSettingsCache();
                                        num2 = new Integer(86400);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 5;
                                        if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                            SettingsCache settingsCache12 = this.this$0.getSettingsCache();
                                            Long l7 = new Long(System.currentTimeMillis());
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        }
                                    }
                                } else {
                                    SettingsCache settingsCache13 = this.this$0.getSettingsCache();
                                    Integer num5 = (Integer) ref$ObjectRef3.f87429a;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 4;
                                }
                            }
                        } else if (((Integer) ref$ObjectRef3.f87429a) != null) {
                            unit = null;
                            if (unit != null) {
                                SettingsCache settingsCache14 = this.this$0.getSettingsCache();
                                Long l8 = new Long(System.currentTimeMillis());
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            } else {
                                settingsCache3 = this.this$0.getSettingsCache();
                                num2 = new Integer(86400);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                    SettingsCache settingsCache15 = this.this$0.getSettingsCache();
                                    Long l9 = new Long(System.currentTimeMillis());
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                }
                            }
                        } else {
                            SettingsCache settingsCache16 = this.this$0.getSettingsCache();
                            Integer num6 = (Integer) ref$ObjectRef3.f87429a;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 4;
                        }
                    }
                    break;
                } else {
                    ref$ObjectRef2 = ref$ObjectRef6;
                    ref$ObjectRef3 = ref$ObjectRef7;
                    if (((Integer) ref$ObjectRef.f87429a) != null) {
                        settingsCache = this.this$0.getSettingsCache();
                        num = (Integer) ref$ObjectRef.f87429a;
                        this.L$0 = ref$ObjectRef2;
                        this.L$1 = ref$ObjectRef3;
                        this.L$2 = null;
                        this.label = 2;
                        if (settingsCache.updateSessionRestartTimeout(num, this) != coroutineSingletons) {
                            if (((Double) ref$ObjectRef2.f87429a) != null) {
                                settingsCache2 = this.this$0.getSettingsCache();
                                d2 = (Double) ref$ObjectRef2.f87429a;
                                this.L$0 = ref$ObjectRef3;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 3;
                                if (settingsCache2.updateSamplingRate(d2, this) != coroutineSingletons) {
                                    if (((Integer) ref$ObjectRef3.f87429a) != null) {
                                        unit = null;
                                        if (unit != null) {
                                            SettingsCache settingsCache17 = this.this$0.getSettingsCache();
                                            Long l10 = new Long(System.currentTimeMillis());
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        } else {
                                            settingsCache3 = this.this$0.getSettingsCache();
                                            num2 = new Integer(86400);
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 5;
                                            if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                                SettingsCache settingsCache18 = this.this$0.getSettingsCache();
                                                Long l11 = new Long(System.currentTimeMillis());
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 6;
                                            }
                                        }
                                    } else {
                                        SettingsCache settingsCache19 = this.this$0.getSettingsCache();
                                        Integer num7 = (Integer) ref$ObjectRef3.f87429a;
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 4;
                                    }
                                }
                            } else if (((Integer) ref$ObjectRef3.f87429a) != null) {
                                unit = null;
                                if (unit != null) {
                                    SettingsCache settingsCache110 = this.this$0.getSettingsCache();
                                    Long l12 = new Long(System.currentTimeMillis());
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                } else {
                                    settingsCache3 = this.this$0.getSettingsCache();
                                    num2 = new Integer(86400);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                        SettingsCache settingsCache111 = this.this$0.getSettingsCache();
                                        Long l13 = new Long(System.currentTimeMillis());
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    }
                                }
                            } else {
                                SettingsCache settingsCache112 = this.this$0.getSettingsCache();
                                Integer num8 = (Integer) ref$ObjectRef3.f87429a;
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 4;
                            }
                        }
                    } else if (((Double) ref$ObjectRef2.f87429a) != null) {
                        settingsCache2 = this.this$0.getSettingsCache();
                        d2 = (Double) ref$ObjectRef2.f87429a;
                        this.L$0 = ref$ObjectRef3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (settingsCache2.updateSamplingRate(d2, this) != coroutineSingletons) {
                            if (((Integer) ref$ObjectRef3.f87429a) != null) {
                                unit = null;
                                if (unit != null) {
                                    SettingsCache settingsCache113 = this.this$0.getSettingsCache();
                                    Long l14 = new Long(System.currentTimeMillis());
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                } else {
                                    settingsCache3 = this.this$0.getSettingsCache();
                                    num2 = new Integer(86400);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                        SettingsCache settingsCache114 = this.this$0.getSettingsCache();
                                        Long l15 = new Long(System.currentTimeMillis());
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    }
                                }
                            } else {
                                SettingsCache settingsCache115 = this.this$0.getSettingsCache();
                                Integer num9 = (Integer) ref$ObjectRef3.f87429a;
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 4;
                            }
                        }
                    } else if (((Integer) ref$ObjectRef3.f87429a) != null) {
                        unit = null;
                        if (unit != null) {
                            SettingsCache settingsCache116 = this.this$0.getSettingsCache();
                            Long l16 = new Long(System.currentTimeMillis());
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                        } else {
                            settingsCache3 = this.this$0.getSettingsCache();
                            num2 = new Integer(86400);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                SettingsCache settingsCache117 = this.this$0.getSettingsCache();
                                Long l17 = new Long(System.currentTimeMillis());
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            }
                        }
                    } else {
                        SettingsCache settingsCache118 = this.this$0.getSettingsCache();
                        Integer num10 = (Integer) ref$ObjectRef3.f87429a;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                    }
                    break;
                }
                return coroutineSingletons;
            case 1:
                ref$ObjectRef3 = (Ref$ObjectRef) this.L$2;
                ref$ObjectRef5 = (Ref$ObjectRef) this.L$1;
                ref$ObjectRef4 = (Ref$ObjectRef) this.L$0;
                l.b(obj);
                ref$ObjectRef = ref$ObjectRef5;
                ref$ObjectRef2 = ref$ObjectRef4;
                if (((Integer) ref$ObjectRef.f87429a) != null) {
                    settingsCache = this.this$0.getSettingsCache();
                    num = (Integer) ref$ObjectRef.f87429a;
                    this.L$0 = ref$ObjectRef2;
                    this.L$1 = ref$ObjectRef3;
                    this.L$2 = null;
                    this.label = 2;
                    if (settingsCache.updateSessionRestartTimeout(num, this) != coroutineSingletons) {
                        if (((Double) ref$ObjectRef2.f87429a) != null) {
                            settingsCache2 = this.this$0.getSettingsCache();
                            d2 = (Double) ref$ObjectRef2.f87429a;
                            this.L$0 = ref$ObjectRef3;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 3;
                            if (settingsCache2.updateSamplingRate(d2, this) != coroutineSingletons) {
                                if (((Integer) ref$ObjectRef3.f87429a) != null) {
                                    unit = null;
                                    if (unit != null) {
                                        SettingsCache settingsCache119 = this.this$0.getSettingsCache();
                                        Long l18 = new Long(System.currentTimeMillis());
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    } else {
                                        settingsCache3 = this.this$0.getSettingsCache();
                                        num2 = new Integer(86400);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 5;
                                        if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                            SettingsCache settingsCache1110 = this.this$0.getSettingsCache();
                                            Long l19 = new Long(System.currentTimeMillis());
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                        }
                                    }
                                } else {
                                    SettingsCache settingsCache1111 = this.this$0.getSettingsCache();
                                    Integer num11 = (Integer) ref$ObjectRef3.f87429a;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 4;
                                }
                            }
                        } else if (((Integer) ref$ObjectRef3.f87429a) != null) {
                            unit = null;
                            if (unit != null) {
                                SettingsCache settingsCache1112 = this.this$0.getSettingsCache();
                                Long l110 = new Long(System.currentTimeMillis());
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            } else {
                                settingsCache3 = this.this$0.getSettingsCache();
                                num2 = new Integer(86400);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                    SettingsCache settingsCache1113 = this.this$0.getSettingsCache();
                                    Long l111 = new Long(System.currentTimeMillis());
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                }
                            }
                        } else {
                            SettingsCache settingsCache1114 = this.this$0.getSettingsCache();
                            Integer num12 = (Integer) ref$ObjectRef3.f87429a;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 4;
                        }
                    }
                    break;
                } else {
                    if (((Double) ref$ObjectRef2.f87429a) != null) {
                        settingsCache2 = this.this$0.getSettingsCache();
                        d2 = (Double) ref$ObjectRef2.f87429a;
                        this.L$0 = ref$ObjectRef3;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        if (settingsCache2.updateSamplingRate(d2, this) != coroutineSingletons) {
                            if (((Integer) ref$ObjectRef3.f87429a) != null) {
                                unit = null;
                                if (unit != null) {
                                    SettingsCache settingsCache1115 = this.this$0.getSettingsCache();
                                    Long l112 = new Long(System.currentTimeMillis());
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                } else {
                                    settingsCache3 = this.this$0.getSettingsCache();
                                    num2 = new Integer(86400);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 5;
                                    if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                        SettingsCache settingsCache1116 = this.this$0.getSettingsCache();
                                        Long l113 = new Long(System.currentTimeMillis());
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 6;
                                    }
                                }
                            } else {
                                SettingsCache settingsCache1117 = this.this$0.getSettingsCache();
                                Integer num13 = (Integer) ref$ObjectRef3.f87429a;
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 4;
                            }
                        }
                    } else if (((Integer) ref$ObjectRef3.f87429a) != null) {
                        unit = null;
                        if (unit != null) {
                            SettingsCache settingsCache1118 = this.this$0.getSettingsCache();
                            Long l114 = new Long(System.currentTimeMillis());
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                        } else {
                            settingsCache3 = this.this$0.getSettingsCache();
                            num2 = new Integer(86400);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                SettingsCache settingsCache1119 = this.this$0.getSettingsCache();
                                Long l115 = new Long(System.currentTimeMillis());
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            }
                        }
                    } else {
                        SettingsCache settingsCache11110 = this.this$0.getSettingsCache();
                        Integer num14 = (Integer) ref$ObjectRef3.f87429a;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                    }
                    break;
                }
                return coroutineSingletons;
            case 2:
                ref$ObjectRef3 = (Ref$ObjectRef) this.L$1;
                ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
                l.b(obj);
                if (((Double) ref$ObjectRef2.f87429a) != null) {
                    settingsCache2 = this.this$0.getSettingsCache();
                    d2 = (Double) ref$ObjectRef2.f87429a;
                    this.L$0 = ref$ObjectRef3;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    if (settingsCache2.updateSamplingRate(d2, this) != coroutineSingletons) {
                        if (((Integer) ref$ObjectRef3.f87429a) != null) {
                            unit = null;
                            if (unit != null) {
                                SettingsCache settingsCache11111 = this.this$0.getSettingsCache();
                                Long l116 = new Long(System.currentTimeMillis());
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            } else {
                                settingsCache3 = this.this$0.getSettingsCache();
                                num2 = new Integer(86400);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 5;
                                if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                    SettingsCache settingsCache11112 = this.this$0.getSettingsCache();
                                    Long l117 = new Long(System.currentTimeMillis());
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                }
                            }
                        } else {
                            SettingsCache settingsCache11113 = this.this$0.getSettingsCache();
                            Integer num15 = (Integer) ref$ObjectRef3.f87429a;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 4;
                        }
                    }
                    break;
                } else {
                    if (((Integer) ref$ObjectRef3.f87429a) != null) {
                        unit = null;
                        if (unit != null) {
                            SettingsCache settingsCache11114 = this.this$0.getSettingsCache();
                            Long l118 = new Long(System.currentTimeMillis());
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                        } else {
                            settingsCache3 = this.this$0.getSettingsCache();
                            num2 = new Integer(86400);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                                SettingsCache settingsCache11115 = this.this$0.getSettingsCache();
                                Long l119 = new Long(System.currentTimeMillis());
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 6;
                            }
                        }
                    } else {
                        SettingsCache settingsCache11116 = this.this$0.getSettingsCache();
                        Integer num16 = (Integer) ref$ObjectRef3.f87429a;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                    }
                    break;
                }
                return coroutineSingletons;
            case 3:
                ref$ObjectRef3 = (Ref$ObjectRef) this.L$0;
                l.b(obj);
                if (((Integer) ref$ObjectRef3.f87429a) != null) {
                    SettingsCache settingsCache11117 = this.this$0.getSettingsCache();
                    Integer num17 = (Integer) ref$ObjectRef3.f87429a;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 4;
                    break;
                } else {
                    unit = null;
                    if (unit != null) {
                        SettingsCache settingsCache11118 = this.this$0.getSettingsCache();
                        Long l1110 = new Long(System.currentTimeMillis());
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                    } else {
                        settingsCache3 = this.this$0.getSettingsCache();
                        num2 = new Integer(86400);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 5;
                        if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                            SettingsCache settingsCache11119 = this.this$0.getSettingsCache();
                            Long l1111 = new Long(System.currentTimeMillis());
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 6;
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 4:
                l.b(obj);
                unit = Unit.f87273a;
                if (unit != null) {
                    settingsCache3 = this.this$0.getSettingsCache();
                    num2 = new Integer(86400);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 5;
                    if (settingsCache3.updateSessionCacheDuration(num2, this) != coroutineSingletons) {
                        SettingsCache settingsCache111110 = this.this$0.getSettingsCache();
                        Long l1112 = new Long(System.currentTimeMillis());
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                    }
                    break;
                } else {
                    SettingsCache settingsCache111111 = this.this$0.getSettingsCache();
                    Long l1113 = new Long(System.currentTimeMillis());
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 6;
                    break;
                }
                return coroutineSingletons;
            case 5:
                l.b(obj);
                SettingsCache settingsCache111112 = this.this$0.getSettingsCache();
                Long l1114 = new Long(System.currentTimeMillis());
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 6;
                break;
            case 6:
                l.b(obj);
                return Unit.f87273a;
            default:
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
