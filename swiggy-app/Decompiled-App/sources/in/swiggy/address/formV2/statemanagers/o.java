package in.swiggy.address.formV2.statemanagers;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.addresskit.models.MovieBeamAddressContext;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.TowerInfo;
import in.swiggy.android.tejas.feature.listing.v;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.e0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends ViewModel {
    public final j0 A;
    public final d0 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f28057a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f28058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f28059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f28060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p0 f28061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.voiceDirections.a f28062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.buildingPhoto.g f28063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f28064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f28065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f28066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f28067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f28068m;
    public final in.swiggy.koordinates.compass.core.b n;
    public final PoiLabellingXpVariant o;
    public final in.swiggy.address.formV2.analytics.b p;
    public final String q;
    public final long r;
    public u1 s;
    public m t;
    public final q0 u;
    public final q0 v;
    public final q0 w;
    public final k x;
    public final j0 y;
    public final d0 z;

    public o(i iVar, f fVar, p pVar, c cVar, in.swiggy.android.swiggylocation.base.a aVar, p0 p0Var, in.swiggy.address.formV2.statemanagers.voiceDirections.a aVar2, in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar, in.swiggy.android.repositories.interfaces.a aVar3, dagger.a aVar4, dagger.a aVar5, in.swiggy.android.mvvm.services.k kVar, s sVar, in.swiggy.koordinates.compass.core.b bVar, PoiLabellingXpVariant poiLabellingXpVariant, in.swiggy.address.formV2.analytics.b bVar2) {
        iVar.getClass();
        fVar.getClass();
        pVar.getClass();
        cVar.getClass();
        aVar.getClass();
        p0Var.getClass();
        aVar2.getClass();
        gVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        kVar.getClass();
        sVar.getClass();
        bVar.getClass();
        poiLabellingXpVariant.getClass();
        bVar2.getClass();
        this.f28057a = iVar;
        this.b = fVar;
        this.f28058c = pVar;
        this.f28059d = cVar;
        this.f28060e = aVar;
        this.f28061f = p0Var;
        this.f28062g = aVar2;
        this.f28063h = gVar;
        this.f28064i = aVar3;
        this.f28065j = aVar4;
        this.f28066k = aVar5;
        this.f28067l = kVar;
        this.f28068m = sVar;
        this.n = bVar;
        this.o = poiLabellingXpVariant;
        this.p = bVar2;
        this.q = "SaveAddressStateManager";
        this.r = 2500L;
        Boolean bool = Boolean.FALSE;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(bool);
        this.u = q0VarA;
        this.v = kotlinx.coroutines.flow.i.a(bool);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(null);
        this.w = q0VarA2;
        this.x = new k(kotlinx.coroutines.flow.i.d(q0VarA), kotlinx.coroutines.flow.i.d(q0VarA2));
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.y = j0VarB;
        this.z = kotlinx.coroutines.flow.i.c(j0VarB);
        j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.A = j0VarB2;
        this.B = kotlinx.coroutines.flow.i.c(j0VarB2);
    }

    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object J3(o oVar, ContinuationImpl continuationImpl) {
        SaveAddressStateManager$createNewAddress$1 saveAddressStateManager$createNewAddress$1;
        in.swiggy.android.tejas.feature.address.model.b bVar;
        String str;
        in.swiggy.android.tejas.feature.address.model.i iVar;
        p0 p0Var = oVar.f28061f;
        if (continuationImpl instanceof SaveAddressStateManager$createNewAddress$1) {
            saveAddressStateManager$createNewAddress$1 = (SaveAddressStateManager$createNewAddress$1) continuationImpl;
            int i2 = saveAddressStateManager$createNewAddress$1.f27892e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                saveAddressStateManager$createNewAddress$1.f27892e = i2 - Integer.MIN_VALUE;
            } else {
                saveAddressStateManager$createNewAddress$1 = new SaveAddressStateManager$createNewAddress$1(oVar, continuationImpl);
            }
        } else {
            saveAddressStateManager$createNewAddress$1 = new SaveAddressStateManager$createNewAddress$1(oVar, continuationImpl);
        }
        Object objC = saveAddressStateManager$createNewAddress$1.f27890c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = saveAddressStateManager$createNewAddress$1.f27892e;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    iVar = saveAddressStateManager$createNewAddress$1.b;
                    bVar = saveAddressStateManager$createNewAddress$1.f27889a;
                    kotlin.l.b(objC);
                } else if (i3 == 2) {
                    kotlin.l.b(objC);
                    saveAddressStateManager$createNewAddress$1.f27889a = null;
                    saveAddressStateManager$createNewAddress$1.b = null;
                    saveAddressStateManager$createNewAddress$1.f27892e = 3;
                    if (oVar.X3((in.swiggy.android.tejas.feature.address.model.a) objC, saveAddressStateManager$createNewAddress$1) == obj) {
                        return obj;
                    }
                } else if (i3 != 3) {
                    if (i3 == 4) {
                    } else {
                        if (i3 != 5) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    kotlin.l.b(objC);
                } else {
                    kotlin.l.b(objC);
                }
                return Unit.f87273a;
            }
            kotlin.l.b(objC);
            in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) oVar.f28064i;
            String strB = fVar.B();
            strB.getClass();
            String strD = fVar.D();
            strD.getClass();
            bVar = new in.swiggy.android.tejas.feature.address.model.b(strB, strD);
            Address address = ((AddressFormConfig) p0Var.getValue()).getAddress();
            in.swiggy.android.tejas.feature.address.model.i iVarM3 = oVar.M3(address);
            if (Intrinsics.e(((AddressFormConfig) p0Var.getValue()).getSource(), "manage-address")) {
                str = "add_address_screen";
            } else {
                str = ((AddressFormConfig) p0Var.getValue()).getSource() + "_screen";
            }
            iVarM3.I(str);
            saveAddressStateManager$createNewAddress$1.f27889a = bVar;
            saveAddressStateManager$createNewAddress$1.b = iVarM3;
            saveAddressStateManager$createNewAddress$1.f27892e = 1;
            if (oVar.T3(iVarM3, address, saveAddressStateManager$createNewAddress$1) == obj) {
                return obj;
            }
            iVar = iVarM3;
            in.swiggy.android.tejas.feature.address.v2.usecase.a aVar = (in.swiggy.android.tejas.feature.address.v2.usecase.a) oVar.f28065j.get();
            saveAddressStateManager$createNewAddress$1.f27889a = null;
            saveAddressStateManager$createNewAddress$1.b = null;
            saveAddressStateManager$createNewAddress$1.f27892e = 2;
            objC = aVar.c(iVar, bVar, saveAddressStateManager$createNewAddress$1);
            if (objC == obj) {
                return obj;
            }
            saveAddressStateManager$createNewAddress$1.f27889a = null;
            saveAddressStateManager$createNewAddress$1.b = null;
            saveAddressStateManager$createNewAddress$1.f27892e = 3;
            if (oVar.X3((in.swiggy.android.tejas.feature.address.model.a) objC, saveAddressStateManager$createNewAddress$1) == obj) {
                return obj;
            }
        } catch (UnknownHostException unused) {
            saveAddressStateManager$createNewAddress$1.f27889a = null;
            saveAddressStateManager$createNewAddress$1.b = null;
            saveAddressStateManager$createNewAddress$1.f27892e = 4;
            if (oVar.R3(saveAddressStateManager$createNewAddress$1) == obj) {
                return obj;
            }
        } catch (CancellationException e2) {
            q0 q0Var = oVar.v;
            Boolean bool = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool);
            throw e2;
        } catch (Exception e3) {
            String str2 = oVar.q;
            String message = e3.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            LogInstrumentation.d(str2, message);
            saveAddressStateManager$createNewAddress$1.f27889a = null;
            saveAddressStateManager$createNewAddress$1.b = null;
            saveAddressStateManager$createNewAddress$1.f27892e = 5;
            if (oVar.S3(saveAddressStateManager$createNewAddress$1) == obj) {
                return obj;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object K3(o oVar, ContinuationImpl continuationImpl) {
        SaveAddressStateManager$updateAddress$1 saveAddressStateManager$updateAddress$1;
        in.swiggy.android.tejas.feature.address.model.b bVar;
        String str;
        in.swiggy.android.tejas.feature.address.model.k kVar;
        p0 p0Var = oVar.f28061f;
        if (continuationImpl instanceof SaveAddressStateManager$updateAddress$1) {
            saveAddressStateManager$updateAddress$1 = (SaveAddressStateManager$updateAddress$1) continuationImpl;
            int i2 = saveAddressStateManager$updateAddress$1.f27907e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                saveAddressStateManager$updateAddress$1.f27907e = i2 - Integer.MIN_VALUE;
            } else {
                saveAddressStateManager$updateAddress$1 = new SaveAddressStateManager$updateAddress$1(oVar, continuationImpl);
            }
        } else {
            saveAddressStateManager$updateAddress$1 = new SaveAddressStateManager$updateAddress$1(oVar, continuationImpl);
        }
        Object objC = saveAddressStateManager$updateAddress$1.f27905c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = saveAddressStateManager$updateAddress$1.f27907e;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    kVar = saveAddressStateManager$updateAddress$1.b;
                    bVar = saveAddressStateManager$updateAddress$1.f27904a;
                    kotlin.l.b(objC);
                } else if (i3 == 2) {
                    kotlin.l.b(objC);
                    saveAddressStateManager$updateAddress$1.f27904a = null;
                    saveAddressStateManager$updateAddress$1.b = null;
                    saveAddressStateManager$updateAddress$1.f27907e = 3;
                    if (oVar.X3((in.swiggy.android.tejas.feature.address.model.a) objC, saveAddressStateManager$updateAddress$1) == obj) {
                        return obj;
                    }
                } else if (i3 != 3) {
                    if (i3 == 4) {
                    } else {
                        if (i3 != 5) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    kotlin.l.b(objC);
                } else {
                    kotlin.l.b(objC);
                }
                return Unit.f87273a;
            }
            kotlin.l.b(objC);
            in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) oVar.f28064i;
            String strB = fVar.B();
            strB.getClass();
            String strD = fVar.D();
            strD.getClass();
            bVar = new in.swiggy.android.tejas.feature.address.model.b(strB, strD);
            Address address = ((AddressFormConfig) p0Var.getValue()).getAddress();
            in.swiggy.android.tejas.feature.address.model.k kVarO3 = oVar.O3(address);
            if (Intrinsics.e(((AddressFormConfig) p0Var.getValue()).getSource(), "manage-address")) {
                str = "add_address_screen";
            } else {
                str = ((AddressFormConfig) p0Var.getValue()).getSource() + "_screen";
            }
            kVarO3.I(str);
            saveAddressStateManager$updateAddress$1.f27904a = bVar;
            saveAddressStateManager$updateAddress$1.b = kVarO3;
            saveAddressStateManager$updateAddress$1.f27907e = 1;
            if (oVar.T3(kVarO3, address, saveAddressStateManager$updateAddress$1) == obj) {
                return obj;
            }
            kVar = kVarO3;
            in.swiggy.android.tejas.feature.address.v2.usecase.g gVar = (in.swiggy.android.tejas.feature.address.v2.usecase.g) oVar.f28066k.get();
            saveAddressStateManager$updateAddress$1.f27904a = null;
            saveAddressStateManager$updateAddress$1.b = null;
            saveAddressStateManager$updateAddress$1.f27907e = 2;
            objC = gVar.c(kVar, bVar, saveAddressStateManager$updateAddress$1);
            if (objC == obj) {
                return obj;
            }
            saveAddressStateManager$updateAddress$1.f27904a = null;
            saveAddressStateManager$updateAddress$1.b = null;
            saveAddressStateManager$updateAddress$1.f27907e = 3;
            if (oVar.X3((in.swiggy.android.tejas.feature.address.model.a) objC, saveAddressStateManager$updateAddress$1) == obj) {
                return obj;
            }
        } catch (UnknownHostException unused) {
            saveAddressStateManager$updateAddress$1.f27904a = null;
            saveAddressStateManager$updateAddress$1.b = null;
            saveAddressStateManager$updateAddress$1.f27907e = 4;
            if (oVar.R3(saveAddressStateManager$updateAddress$1) == obj) {
                return obj;
            }
        } catch (CancellationException e2) {
            q0 q0Var = oVar.v;
            Boolean bool = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool);
            throw e2;
        } catch (Exception e3) {
            String str2 = oVar.q;
            String message = e3.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            LogInstrumentation.d(str2, message);
            saveAddressStateManager$updateAddress$1.f27904a = null;
            saveAddressStateManager$updateAddress$1.b = null;
            saveAddressStateManager$updateAddress$1.f27907e = 5;
            if (oVar.S3(saveAddressStateManager$updateAddress$1) == obj) {
                return obj;
            }
        }
        return Unit.f87273a;
    }

    public final void L3(boolean z) {
        if (z) {
            AddressFromAnalyticsActions addressFromAnalyticsActions = AddressFromAnalyticsActions.EDIT_ADDRESS;
            in.swiggy.address.formV2.analytics.b bVar = this.p;
            bVar.getClass();
            addressFromAnalyticsActions.getClass();
            in.swiggy.address.formV2.analytics.b.i(bVar, "click-confirm-address-dialog", addressFromAnalyticsActions.getType(), null, 12);
        }
        this.w.k(null);
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.v;
        q0Var.getClass();
        q0Var.l(null, bool);
    }

    public final in.swiggy.android.tejas.feature.address.model.i M3(Address address) {
        W3(address);
        if (((AddressFormConfig) this.f28061f.getValue()).isMovieBeamFlow()) {
            address.l1(z.c("MOVIEBEAM"));
        }
        in.swiggy.android.tejas.feature.address.model.i iVarC = address.c();
        iVarC.S(((in.swiggy.android.repositories.saveablecontexts.f) this.f28064i).t());
        return iVarC;
    }

    public final String N3() {
        int i2 = n.f28056a[((AddressTag) this.b.f28015f.f87960a.getValue()).ordinal()];
        if (i2 == 1) {
            return "Home";
        }
        if (i2 == 2) {
            return "Work";
        }
        if (i2 == 3) {
            return "Other";
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public final in.swiggy.android.tejas.feature.address.model.k O3(Address address) {
        W3(address);
        in.swiggy.android.tejas.feature.address.model.k kVarF = address.f();
        kVarF.U(((in.swiggy.android.repositories.saveablecontexts.f) this.f28064i).t());
        return kVarF;
    }

    public final String P3() {
        String area;
        String addressString;
        p0 p0Var = this.f28061f;
        Address address = ((AddressFormConfig) p0Var.getValue()).getAddress();
        f fVar = this.b;
        String strM = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28011a.f87960a.getValue()).f27961a;
        String str = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.b.f87960a.getValue()).f27961a;
        String str2 = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28012c.f87960a.getValue()).f27961a;
        TowerInfo towerInfo = ((AddressFormConfig) p0Var.getValue()).getAddress().getTowerInfo();
        String name = towerInfo != null ? towerInfo.getName() : null;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = ((AddressFormConfig) p0Var.getValue()).getSearchedLocationUiDataConfiguration();
        if (searchedLocationUiDataConfiguration == null || (area = searchedLocationUiDataConfiguration.getPlaceSearchTitle()) == null) {
            area = address.getArea();
        }
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration2 = ((AddressFormConfig) p0Var.getValue()).getSearchedLocationUiDataConfiguration();
        if (searchedLocationUiDataConfiguration2 == null || (addressString = searchedLocationUiDataConfiguration2.getPlaceSearchSubTitle()) == null) {
            addressString = address.getAddressString();
        }
        if (strM.length() <= 0) {
            strM = "";
        }
        if (str2.length() > 0) {
            in.swiggy.android.tejas.feature.address.model.c.INSTANCE.getClass();
            strM = androidx.camera.camera2.internal.l.p(strM, ", ", in.swiggy.android.tejas.feature.address.model.c.a(), str2);
        }
        if (name != null && !StringsKt.T(name)) {
            strM = w.m(strM, ", ", name);
        }
        if (str.length() > 0) {
            strM = w.m(strM, ", ", str);
        }
        if (area != null && area.length() != 0) {
            strM = w.m(strM, ", ", area);
        }
        return (addressString == null || addressString.length() == 0) ? strM : w.m(strM, ", ", addressString);
    }

    public final String Q3() {
        i iVar = this.f28057a;
        String str = ((in.swiggy.address.formV2.statemanagers.common.a) iVar.b.f87960a.getValue()).f27961a;
        boolean zBooleanValue = ((Boolean) iVar.f28033d.f87960a.getValue()).booleanValue();
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f28064i;
        return (zBooleanValue || !fVar.S()) ? w.m(str, ", ", ((in.swiggy.address.formV2.statemanagers.common.a) iVar.f28032c.f87960a.getValue()).f27961a) : w.m(str, ", ", fVar.z());
    }

    public final Object R3(ContinuationImpl continuationImpl) {
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.v;
        q0Var.getClass();
        q0Var.l(null, bool);
        L3(false);
        Object objY3 = Y3("Looks like you are offline. Please check your internet connection and try again.", continuationImpl);
        return objY3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objY3 : Unit.f87273a;
    }

    public final Object S3(ContinuationImpl continuationImpl) {
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.v;
        q0Var.getClass();
        q0Var.l(null, bool);
        L3(false);
        Object objY3 = Y3("Something went wrong. Please try again later.", continuationImpl);
        return objY3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objY3 : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object T3(in.swiggy.android.tejas.feature.address.model.d dVar, Address address, ContinuationImpl continuationImpl) throws Exception {
        SaveAddressStateManager$handleVoiceRecording$1 saveAddressStateManager$handleVoiceRecording$1;
        if (continuationImpl instanceof SaveAddressStateManager$handleVoiceRecording$1) {
            saveAddressStateManager$handleVoiceRecording$1 = (SaveAddressStateManager$handleVoiceRecording$1) continuationImpl;
            int i2 = saveAddressStateManager$handleVoiceRecording$1.f27896e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                saveAddressStateManager$handleVoiceRecording$1.f27896e = i2 - Integer.MIN_VALUE;
            } else {
                saveAddressStateManager$handleVoiceRecording$1 = new SaveAddressStateManager$handleVoiceRecording$1(this, continuationImpl);
            }
        } else {
            saveAddressStateManager$handleVoiceRecording$1 = new SaveAddressStateManager$handleVoiceRecording$1(this, continuationImpl);
        }
        Object objS = saveAddressStateManager$handleVoiceRecording$1.f27894c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = saveAddressStateManager$handleVoiceRecording$1.f27896e;
        if (i3 == 0) {
            kotlin.l.b(objS);
            in.swiggy.address.formV2.statemanagers.voiceDirections.f fVar = (in.swiggy.address.formV2.statemanagers.voiceDirections.f) this.f28062g;
            VoiceRecordingState voiceRecordingState = (VoiceRecordingState) fVar.t.f87960a.getValue();
            boolean z = fVar.f28126k != null && (voiceRecordingState == VoiceRecordingState.RECORDED || voiceRecordingState == VoiceRecordingState.PLAYING || voiceRecordingState == VoiceRecordingState.PAUSED);
            boolean z2 = ((VoiceRecordingState) fVar.t.f87960a.getValue()) == VoiceRecordingState.IDLE;
            if (z) {
                saveAddressStateManager$handleVoiceRecording$1.f27893a = dVar;
                saveAddressStateManager$handleVoiceRecording$1.b = address;
                saveAddressStateManager$handleVoiceRecording$1.f27896e = 1;
                objS = fVar.s(saveAddressStateManager$handleVoiceRecording$1);
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (z2) {
                dVar.Q(null);
                address.p1(null);
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        address = saveAddressStateManager$handleVoiceRecording$1.b;
        dVar = saveAddressStateManager$handleVoiceRecording$1.f27893a;
        kotlin.l.b(objS);
        String str = (String) objS;
        if (str != null) {
            dVar.Q(str);
            address.p1(str);
        }
        return Unit.f87273a;
    }

    public final void U3() {
        p0 p0Var = this.f28061f;
        if (((AddressFormConfig) p0Var.getValue()).isMovieBeamFlow()) {
            Address address = ((AddressFormConfig) p0Var.getValue()).getAddress();
            String flatNo = address.getFlatNo();
            if (flatNo == null) {
                flatNo = "";
            }
            String addressLine2 = address.getAddressLine2();
            if (addressLine2 == null) {
                addressLine2 = "";
            }
            String annotationString = address.getAnnotationString();
            this.t = new m(flatNo, addressLine2, annotationString != null ? annotationString : "");
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.f28068m.R0(), null, new SaveAddressStateManager$initialize$1(this, null), 2);
    }

    public final void V3() {
        q0 q0Var = this.v;
        if (((Boolean) q0Var.getValue()).booleanValue()) {
            return;
        }
        u1 u1Var = this.s;
        if (u1Var == null || !u1Var.a()) {
            Boolean bool = Boolean.TRUE;
            q0Var.getClass();
            q0Var.l(null, bool);
            AddressFromAnalyticsActions addressFromAnalyticsActions = AddressFromAnalyticsActions.CONFIRM_ADDRESS;
            in.swiggy.address.formV2.analytics.b bVar = this.p;
            bVar.getClass();
            addressFromAnalyticsActions.getClass();
            in.swiggy.address.formV2.analytics.b.i(bVar, "click-confirm-address-dialog", addressFromAnalyticsActions.getType(), null, 12);
            this.s = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.f28068m.R0(), null, new SaveAddressStateManager$onConfirmAddressClick$1(this, null), 2);
        }
    }

    public final void W3(Address address) {
        String str;
        p0 p0Var = this.f28061f;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = ((AddressFormConfig) p0Var.getValue()).getSearchedLocationUiDataConfiguration();
        String placeSearchTitle = searchedLocationUiDataConfiguration != null ? searchedLocationUiDataConfiguration.getPlaceSearchTitle() : null;
        if (placeSearchTitle != null && placeSearchTitle.length() != 0) {
            SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration2 = ((AddressFormConfig) p0Var.getValue()).getSearchedLocationUiDataConfiguration();
            address.z0(searchedLocationUiDataConfiguration2 != null ? searchedLocationUiDataConfiguration2.getPlaceSearchTitle() : null);
        }
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration3 = ((AddressFormConfig) p0Var.getValue()).getSearchedLocationUiDataConfiguration();
        String placeSearchSubTitle = searchedLocationUiDataConfiguration3 != null ? searchedLocationUiDataConfiguration3.getPlaceSearchSubTitle() : null;
        if (placeSearchSubTitle != null && placeSearchSubTitle.length() != 0) {
            SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration4 = ((AddressFormConfig) p0Var.getValue()).getSearchedLocationUiDataConfiguration();
            address.v0(searchedLocationUiDataConfiguration4 != null ? searchedLocationUiDataConfiguration4.getPlaceSearchSubTitle() : null);
        }
        i iVar = this.f28057a;
        address.Z0(((in.swiggy.address.formV2.statemanagers.common.a) iVar.b.f87960a.getValue()).f27961a);
        address.B0(((in.swiggy.address.formV2.statemanagers.common.a) iVar.f28032c.f87960a.getValue()).f27961a);
        address.q0(N3());
        address.o1(N3());
        f fVar = this.b;
        address.N0(((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28011a.f87960a.getValue()).f27961a);
        address.t0(((in.swiggy.address.formV2.statemanagers.common.a) fVar.b.f87960a.getValue()).f27961a);
        String str2 = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28012c.f87960a.getValue()).f27961a;
        int length = str2.length();
        PoiLabellingXpVariant poiLabellingXpVariant = this.o;
        if (length > 0 && poiLabellingXpVariant != PoiLabellingXpVariant.CONTROL) {
            address.O0(str2);
        }
        if (poiLabellingXpVariant != PoiLabellingXpVariant.CONTROL) {
            address.k1(((AddressFormConfig) p0Var.getValue()).getAddress().getTowerInfo());
        }
        int i2 = n.f28056a[((AddressTag) fVar.f28015f.f87960a.getValue()).ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                i3 = 3;
                if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
            }
        }
        address.y0(i3);
        address.x0(((in.swiggy.address.formV2.statemanagers.common.a) this.f28058c.f28069a.f87960a.getValue()).f27961a);
        address.K0(((in.swiggy.address.formV2.statemanagers.common.a) this.f28059d.f27956a.f87960a.getValue()).f27961a);
        Iterable<in.swiggy.address.formV2.statemanagers.buildingPhoto.c> iterable = (Iterable) this.f28063h.f27952l.getValue();
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar : iterable) {
            if (cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.a) {
                str = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.a) cVar).f27930c;
            } else {
                if (!(cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.b)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                str = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.b) cVar).f27931a;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        address.R0(arrayList);
        address.w0(null);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3  */
    public final Object X3(in.swiggy.android.tejas.feature.address.model.a aVar, ContinuationImpl continuationImpl) {
        Map mapQ;
        Map mapQ2;
        String hotelId;
        boolean z;
        String str;
        Address address = aVar != null ? aVar.getAddress() : null;
        String id = address != null ? address.getId() : null;
        if (address == null || id == null) {
            Object objS3 = S3(continuationImpl);
            return objS3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objS3 : Unit.f87273a;
        }
        p0 p0Var = this.f28061f;
        boolean zIsEditMode = ((AddressFormConfig) p0Var.getValue()).isEditMode();
        in.swiggy.android.repositories.interfaces.a aVar2 = this.f28064i;
        if (zIsEditMode) {
            ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).u0(address);
        } else {
            in.swiggy.android.repositories.address.a aVar3 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).N;
            aVar3.getClass();
            List listA = aVar3.f62734h;
            if (listA == null) {
                listA = aVar3.a();
            }
            if (!listA.contains(address)) {
                ArrayList arrayList = new ArrayList(listA);
                arrayList.add(address);
                e0.s(arrayList);
                aVar3.f62734h = arrayList;
                aVar3.f();
                aVar3.g(aVar3.f62734h);
            }
        }
        in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar = this.f28063h;
        String strValueOf = String.valueOf(((List) gVar.f27953m.f87960a.getValue()).size());
        boolean zIsMovieBeamFlow = ((AddressFormConfig) p0Var.getValue()).isMovieBeamFlow();
        p pVar = this.f28058c;
        f fVar = this.b;
        if (zIsMovieBeamFlow) {
            MovieBeamAddressContext movieBeamContext = ((AddressFormConfig) p0Var.getValue()).getMovieBeamContext();
            if (movieBeamContext == null || (hotelId = movieBeamContext.getHotelId()) == null) {
                mapQ = androidx.compose.ui.unit.a.q("num_image", strValueOf);
            } else {
                m mVar = this.t;
                if (mVar != null) {
                    z = (Intrinsics.e(((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28011a.f87960a.getValue()).f27961a, mVar.f28054a) && Intrinsics.e(((in.swiggy.address.formV2.statemanagers.common.a) fVar.b.f87960a.getValue()).f27961a, mVar.b) && Intrinsics.e(((in.swiggy.address.formV2.statemanagers.common.a) pVar.f28069a.f87960a.getValue()).f27961a, mVar.f28055c)) ? false : true;
                    Pair pair = new Pair("hotel_id", hotelId);
                    if (z) {
                        str = "true";
                    } else {
                        str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    }
                    mapQ = kotlin.collections.p0.g(pair, new Pair("was_edited", str), new Pair("num_image", strValueOf));
                }
                Pair pair2 = new Pair("hotel_id", hotelId);
                if (z) {
                    str = "true";
                } else {
                    str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                mapQ = kotlin.collections.p0.g(pair2, new Pair("was_edited", str), new Pair("num_image", strValueOf));
            }
            mapQ2 = mapQ;
        } else {
            mapQ2 = androidx.compose.ui.unit.a.q("num_image", strValueOf);
        }
        int size = ((List) gVar.f27953m.f87960a.getValue()).size();
        in.swiggy.address.formV2.analytics.b bVar = this.p;
        bVar.getClass();
        b bVar2 = bVar.f27837e;
        i iVar = this.f28057a;
        iVar.getClass();
        fVar.getClass();
        pVar.getClass();
        c cVar = this.f28059d;
        cVar.getClass();
        String string = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) iVar.b.f87960a.getValue()).f27961a).toString();
        String strF = bVar.f(iVar);
        boolean z2 = !((Boolean) iVar.f28033d.f87960a.getValue()).booleanValue();
        String strName = ((AddressTag) fVar.f28015f.f87960a.getValue()).name();
        String str2 = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28011a.f87960a.getValue()).f27961a;
        String str3 = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.b.f87960a.getValue()).f27961a;
        String str4 = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28012c.f87960a.getValue()).f27961a;
        String str5 = ((in.swiggy.address.formV2.statemanagers.common.a) pVar.f28069a.f87960a.getValue()).f27961a;
        String strK = in.swiggy.address.formV2.analytics.b.k(((in.swiggy.address.formV2.statemanagers.common.a) cVar.f27956a.f87960a.getValue()).f27961a);
        String strK2 = in.swiggy.address.formV2.analytics.b.k(address.getVoiceDirectionsUri());
        String id2 = address.getId();
        double latitude = address.getLatitude();
        double longitude = address.getLongitude();
        in.swiggy.koordinates.compass.impl.c cVar2 = (in.swiggy.koordinates.compass.impl.c) bVar.b;
        Address address2 = address;
        in.swiggy.koordinates.compass.core.dataModels.a aVar4 = (in.swiggy.koordinates.compass.core.dataModels.a) cVar2.f85012h.getValue();
        in.swiggy.koordinates.core.e eVar = aVar4 != null ? aVar4.f84847a : null;
        Double dValueOf = eVar != null ? Double.valueOf(eVar.f85061a) : null;
        Double dValueOf2 = eVar != null ? Double.valueOf(eVar.b) : null;
        in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) cVar2.f85010f.getValue();
        in.swiggy.koordinates.compass.core.dataModels.q qVar = jVar.b;
        String str6 = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : "";
        in.swiggy.koordinates.core.e eVar2 = jVar.f84864a;
        in.swiggy.address.formV2.analytics.b.j(bVar, "address-save-success", in.swiggy.address.formV2.analytics.b.d(string, strF, z2, strName, str2, str3, str4, str5, strK2.toString(), strK, dValueOf, dValueOf2, Double.valueOf(latitude), Double.valueOf(longitude), strName, id2, str6, Double.valueOf(eVar2.f85061a), Double.valueOf(eVar2.b), mapQ2, size), in.swiggy.address.formV2.analytics.b.b(((String) bVar2.f27914e.f27910a.f87960a.getValue()).toString(), ((String) bVar2.f27914e.b.f87960a.getValue()).toString(), null, ((AddressFormConfig) bVar.f27836d.getValue()).isEditMode()), 8);
        ((in.swiggy.koordinates.compass.impl.c) this.n).g(new in.swiggy.koordinates.core.e(address2.getLatitude(), address2.getLongitude()), id);
        L3(false);
        Object objEmit = this.A.emit(new in.swiggy.address.formV2.data.e(id, address2.t1()), continuationImpl);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }

    public final Object Y3(String str, ContinuationImpl continuationImpl) {
        int i2 = in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp;
        in.swiggy.android.mvvm.services.k kVar = this.f28067l;
        Drawable drawableMutate = kVar.f(i2).mutate();
        drawableMutate.getClass();
        drawableMutate.setTint(kVar.a(in.swiggy.android.dls.g.errorRed1));
        Object objEmit = this.y.emit(new in.swiggy.address.formV2.data.b(new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableMutate, new com.swiggy.sand.badges.v1.a(10)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, this.r, false, (in.swiggy.android.dls.a) null, 84), AddressFromAnalyticsActions.SAVE_ADDRESS_ERROR_SNEAK), continuationImpl);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }
}
