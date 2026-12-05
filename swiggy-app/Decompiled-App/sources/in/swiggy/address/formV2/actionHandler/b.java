package in.swiggy.address.formV2.actionHandler;

import android.media.MediaPlayer;
import in.swiggy.address.formV2.m;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.g;
import in.swiggy.address.formV2.statemanagers.common.UpdateSource;
import in.swiggy.address.formV2.statemanagers.common.c;
import in.swiggy.address.formV2.statemanagers.common.d;
import in.swiggy.address.formV2.statemanagers.common.e;
import in.swiggy.address.formV2.statemanagers.common.f;
import in.swiggy.address.formV2.statemanagers.common.i;
import in.swiggy.address.formV2.statemanagers.common.k;
import in.swiggy.address.formV2.statemanagers.common.l;
import in.swiggy.address.formV2.statemanagers.common.n;
import in.swiggy.address.formV2.statemanagers.common.o;
import in.swiggy.address.formV2.statemanagers.common.p;
import in.swiggy.address.formV2.statemanagers.common.q;
import in.swiggy.address.formV2.statemanagers.common.s;
import in.swiggy.address.formV2.statemanagers.common.t;
import in.swiggy.address.formV2.statemanagers.common.u;
import in.swiggy.address.formV2.statemanagers.common.v;
import in.swiggy.address.formV2.statemanagers.common.w;
import in.swiggy.address.formV2.statemanagers.common.x;
import in.swiggy.address.formV2.statemanagers.common.y;
import in.swiggy.address.formV2.statemanagers.h;
import in.swiggy.address.formV2.statemanagers.j;
import in.swiggy.address.formV2.statemanagers.r;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.address.formV2.ui.voice.VoiceRecordingAction;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.addresskit.models.AddressTag;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f27832a;

    public b(m mVar) {
        mVar.getClass();
        this.f27832a = mVar;
    }

    public final void a() {
        String str;
        m mVar = this.f27832a;
        mVar.b.L3();
        r rVar = mVar.f27863d;
        AddressTag addressTag = (AddressTag) mVar.f27862c.f28028k.getValue();
        rVar.getClass();
        addressTag.getClass();
        boolean zBooleanValue = ((Boolean) rVar.f28077h.getValue()).booleanValue();
        q0 q0Var = rVar.f28081l;
        if (((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue()).f27966g == UpdateSource.USER_INPUT) {
            return;
        }
        e cVar = d.f27974a;
        if (zBooleanValue) {
            q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, null, null, cVar, 254));
            return;
        }
        if (rVar.o || addressTag != AddressTag.HOUSE) {
            str = (rVar.p || addressTag != AddressTag.OFFICE) ? "" : "Office";
        } else {
            str = "Home";
        }
        String str2 = str;
        if (str2.length() != 0) {
            cVar = new c("Edit", f.f27981a);
        }
        q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str2, null, false, false, UpdateSource.AUTO_POPULATION, y.f27998a, cVar, 62));
    }

    public final void b(in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar) {
        cVar.getClass();
        m mVar = this.f27832a;
        mVar.getClass();
        in.swiggy.address.formV2.analytics.b bVar = mVar.f27868i;
        bVar.getClass();
        in.swiggy.address.formV2.analytics.b.i(bVar, "click-delete-photo-popup", null, "yes", 10);
        g gVar = mVar.f27866g;
        gVar.getClass();
        q0 q0Var = gVar.f27952l;
        Iterable iterable = (Iterable) q0Var.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((in.swiggy.address.formV2.statemanagers.buildingPhoto.c) obj) != cVar) {
                arrayList.add(obj);
            }
        }
        q0Var.l(null, arrayList);
        gVar.r.k(null);
    }

    public final void c(e eVar) {
        eVar.getClass();
        this.f27832a.S3(eVar);
    }

    public final void d(AddressTag addressTag) {
        addressTag.getClass();
        m mVar = this.f27832a;
        mVar.getClass();
        h hVar = mVar.f27862c;
        hVar.getClass();
        in.swiggy.address.formV2.analytics.b bVar = hVar.f28021d;
        q0 q0Var = hVar.f28028k;
        AddressTag addressTag2 = (AddressTag) q0Var.getValue();
        bVar.getClass();
        addressTag2.getClass();
        String strName = addressTag2.name();
        String strName2 = addressTag.name();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        in.swiggy.address.formV2.analytics.b.i(bVar, "click-tag-change", new z(linkedHashMap).toString(), null, 12);
        q0Var.getClass();
        q0Var.l(null, addressTag);
        hVar.N3(addressTag);
        mVar.f27863d.L3(addressTag);
    }

    public final void e(o oVar) {
        oVar.getClass();
        m mVar = this.f27832a;
        in.swiggy.address.formV2.statemanagers.e eVar = mVar.f27864e;
        r rVar = mVar.f27863d;
        j jVar = mVar.b;
        h hVar = mVar.f27862c;
        if (oVar.a()) {
            in.swiggy.address.formV2.analytics.b bVar = hVar.f28021d;
            if (oVar instanceof in.swiggy.address.formV2.statemanagers.common.h) {
                bVar.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar, "click-add-line-1", null, null, 12);
            } else if (oVar instanceof i) {
                bVar.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar, "click-add-line-2", null, null, 12);
            } else if (oVar instanceof in.swiggy.address.formV2.statemanagers.common.j) {
                bVar.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar, "click-floor-number", null, null, 12);
            }
            in.swiggy.address.formV2.analytics.b bVar2 = jVar.f28042g;
            if (oVar instanceof k) {
                bVar2.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar2, "click-receiver-name", null, null, 12);
            } else if (oVar instanceof l) {
                bVar2.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar2, "click-phone-number", null, null, 12);
            }
            rVar.getClass();
            if (oVar instanceof in.swiggy.address.formV2.statemanagers.common.m) {
                in.swiggy.address.formV2.analytics.b bVar3 = rVar.f28078i;
                bVar3.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar3, "click-save-address-as", null, null, 12);
                q0 q0Var = rVar.f28081l;
                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), null, null, false, false, UpdateSource.USER_INPUT, null, d.f27974a, 191));
            }
            eVar.getClass();
            if (oVar instanceof n) {
                in.swiggy.address.formV2.analytics.b bVar4 = eVar.f28004e;
                bVar4.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar4, "click-del-instr", null, null, 12);
                return;
            }
            return;
        }
        q0 q0Var2 = jVar.f28047l;
        q0 q0Var3 = jVar.f28046k;
        in.swiggy.address.formV2.analytics.b bVar5 = jVar.f28042g;
        if (oVar instanceof k) {
            com.facebook.appevents.ml.g gVarM3 = j.M3(((in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue()).b());
            String strB = ((in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue()).b();
            bVar5.getClass();
            strB.getClass();
            in.swiggy.address.formV2.analytics.b.j(bVar5, "filled-receiver-name", in.swiggy.address.formV2.analytics.b.e(strB, in.swiggy.address.formV2.analytics.b.a(gVarM3)), null, 12);
            q0Var3.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue(), null, null, false, false, null, gVarM3, null, 383));
            if (jVar.J3().length() > 0) {
                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), null, null, false, false, null, com.facebook.appevents.ml.g.F(jVar.J3()) ? y.f27998a : new x("Please enter a valid 10 digit phone number."), null, 383));
            }
        } else if (oVar instanceof l) {
            com.facebook.appevents.ml.g gVarN3 = j.N3(jVar.J3());
            String strJ3 = jVar.J3();
            bVar5.getClass();
            strJ3.getClass();
            in.swiggy.address.formV2.analytics.b.j(bVar5, "filled-receiver-phone", in.swiggy.address.formV2.analytics.b.e(strJ3, in.swiggy.address.formV2.analytics.b.a(gVarN3)), null, 12);
            q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), null, null, false, false, null, gVarN3, null, 383));
        }
        q0 q0Var4 = hVar.f28028k;
        q0 q0Var5 = hVar.f28026i;
        q0 q0Var6 = hVar.f28025h;
        q0 q0Var7 = hVar.f28024g;
        rVar.K3(oVar, (AddressTag) q0Var4.getValue());
        in.swiggy.address.formV2.analytics.b bVar6 = hVar.f28021d;
        if (oVar instanceof in.swiggy.address.formV2.statemanagers.common.h) {
            com.facebook.appevents.ml.g gVarO3 = h.O3(StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) q0Var7.getValue()).f27961a).toString());
            String string = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) q0Var7.getValue()).f27961a).toString();
            bVar6.getClass();
            string.getClass();
            in.swiggy.address.formV2.analytics.b.j(bVar6, "filled-address-line-1", in.swiggy.address.formV2.analytics.b.e(string, in.swiggy.address.formV2.analytics.b.a(gVarO3)), null, 12);
            q0Var7.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var7.getValue(), null, null, false, false, null, gVarO3, null, 375));
        } else if (oVar instanceof i) {
            com.facebook.appevents.ml.g gVarP3 = h.P3(StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) q0Var6.getValue()).f27961a).toString());
            String string2 = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) q0Var6.getValue()).f27961a).toString();
            bVar6.getClass();
            string2.getClass();
            in.swiggy.address.formV2.analytics.b.j(bVar6, "filled-add-line-2", in.swiggy.address.formV2.analytics.b.e(string2, in.swiggy.address.formV2.analytics.b.a(gVarP3)), null, 12);
            q0Var6.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var6.getValue(), null, null, false, false, null, gVarP3, null, 375));
        } else if (oVar instanceof in.swiggy.address.formV2.statemanagers.common.j) {
            com.facebook.appevents.ml.g gVarQ3 = h.Q3(StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) q0Var5.getValue()).f27961a).toString());
            String string3 = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) q0Var5.getValue()).f27961a).toString();
            bVar6.getClass();
            string3.getClass();
            in.swiggy.address.formV2.analytics.b.j(bVar6, "filled-floor-number", in.swiggy.address.formV2.analytics.b.e(string3, in.swiggy.address.formV2.analytics.b.a(gVarQ3)), null, 12);
            q0Var5.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var5.getValue(), null, null, false, false, null, gVarQ3, null, 375));
        }
        eVar.getClass();
        q0 q0Var8 = eVar.f28005f;
        if (oVar instanceof n) {
            com.facebook.appevents.ml.g gVarN4 = in.swiggy.address.formV2.statemanagers.e.N3(((in.swiggy.address.formV2.statemanagers.common.a) q0Var8.getValue()).f27961a);
            in.swiggy.address.formV2.analytics.b bVar7 = eVar.f28004e;
            String str = ((in.swiggy.address.formV2.statemanagers.common.a) q0Var8.getValue()).f27961a;
            bVar7.getClass();
            str.getClass();
            in.swiggy.address.formV2.analytics.b.j(bVar7, "filled-del-instr", in.swiggy.address.formV2.analytics.b.e(str, in.swiggy.address.formV2.analytics.b.a(gVarN4)), null, 12);
            q0Var8.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var8.getValue(), null, null, false, false, null, gVarN4, null, 383));
        }
    }

    public final void f(w wVar) {
        wVar.getClass();
        m mVar = this.f27832a;
        mVar.getClass();
        j jVar = mVar.b;
        jVar.getClass();
        if (wVar instanceof s) {
            String str = ((s) wVar).f27993a;
            com.facebook.appevents.ml.g gVarM3 = j.M3(str);
            q0 q0Var = jVar.f28046k;
            q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, gVarM3, null, 318));
        } else if (wVar instanceof t) {
            String str2 = ((t) wVar).f27994a;
            com.facebook.appevents.ml.g gVarN3 = j.N3(str2);
            q0 q0Var2 = jVar.f28047l;
            q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), str2, null, false, false, UpdateSource.USER_INPUT, gVarN3, null, 318));
        }
        h hVar = mVar.f27862c;
        hVar.getClass();
        if (wVar instanceof p) {
            hVar.L3(((p) wVar).f27990a);
        } else if (wVar instanceof q) {
            hVar.M3(((q) wVar).f27991a);
        } else if (wVar instanceof in.swiggy.address.formV2.statemanagers.common.r) {
            String str3 = ((in.swiggy.address.formV2.statemanagers.common.r) wVar).f27992a;
            str3.getClass();
            com.facebook.appevents.ml.g gVarQ3 = h.Q3(str3);
            q0 q0Var3 = hVar.f28026i;
            q0Var3.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue(), str3, null, false, false, UpdateSource.USER_INPUT, gVarQ3, null, 318));
        }
        r rVar = mVar.f27863d;
        rVar.getClass();
        if (wVar instanceof u) {
            String str4 = ((u) wVar).f27995a;
            str4.getClass();
            com.facebook.appevents.ml.g gVarM4 = rVar.M3(str4);
            q0 q0Var4 = rVar.f28081l;
            q0Var4.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var4.getValue(), str4, null, false, false, UpdateSource.USER_INPUT, gVarM4, null, 318));
        }
        in.swiggy.address.formV2.statemanagers.e eVar = mVar.f27864e;
        eVar.getClass();
        if (wVar instanceof v) {
            String str5 = ((v) wVar).f27996a;
            str5.getClass();
            com.facebook.appevents.ml.g gVarN4 = in.swiggy.address.formV2.statemanagers.e.N3(str5);
            q0 q0Var5 = eVar.f28005f;
            q0Var5.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var5.getValue(), str5, null, false, false, UpdateSource.USER_INPUT, gVarN4, null, 318));
        }
    }

    public final void g(VoiceRecordingAction voiceRecordingAction) {
        voiceRecordingAction.getClass();
        int i2 = a.f27831a[voiceRecordingAction.ordinal()];
        m mVar = this.f27832a;
        switch (i2) {
            case 1:
                mVar.f27864e.L3();
                break;
            case 2:
                in.swiggy.address.formV2.statemanagers.e eVar = mVar.f27864e;
                in.swiggy.address.formV2.statemanagers.c cVar = eVar.f28007h;
                if (cVar.f27957c.getValue() == VoiceRecordingState.PLAYING) {
                    Object value = cVar.f27957c.getValue();
                    VoiceRecordingState voiceRecordingState = VoiceRecordingState.PAUSED;
                    if (value != voiceRecordingState) {
                        eVar.J3();
                        in.swiggy.address.formV2.statemanagers.voiceDirections.f fVar = (in.swiggy.address.formV2.statemanagers.voiceDirections.f) eVar.f28002c;
                        fVar.getClass();
                        try {
                            MediaPlayer mediaPlayer = fVar.n;
                            if (mediaPlayer != null) {
                                mediaPlayer.pause();
                            }
                            fVar.r(voiceRecordingState);
                        } catch (CancellationException e2) {
                            throw e2;
                        } catch (Exception e3) {
                            fVar.g(e3);
                        }
                    }
                }
                break;
            case 3:
                mVar.U3();
                break;
            case 4:
                in.swiggy.address.formV2.statemanagers.e eVar2 = mVar.f27864e;
                in.swiggy.address.formV2.statemanagers.c cVar2 = eVar2.f28007h;
                if (cVar2.f27957c.getValue() == VoiceRecordingState.RECORDING && cVar2.f27957c.getValue() != VoiceRecordingState.RECORDED) {
                    eVar2.J3();
                    ((in.swiggy.address.formV2.statemanagers.voiceDirections.f) eVar2.f28002c).p();
                }
                break;
            case 5:
                mVar.O3(false, AddressFromAnalyticsActions.CONFIRM);
                in.swiggy.address.formV2.statemanagers.e eVar3 = mVar.f27864e;
                in.swiggy.address.formV2.analytics.b bVar = eVar3.f28004e;
                bVar.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar, "click-vn-dialog", "yes", null, 12);
                in.swiggy.address.formV2.statemanagers.voiceDirections.f fVar2 = (in.swiggy.address.formV2.statemanagers.voiceDirections.f) eVar3.f28002c;
                fVar2.getClass();
                fVar2.r(VoiceRecordingState.IDLE);
                fVar2.j();
                break;
            case 6:
                mVar.f27864e.K3();
                break;
            case 7:
                mVar.O3(true, AddressFromAnalyticsActions.OPEN);
                break;
            default:
                androidx.work.impl.model.p.j();
                return;
        }
        mVar.getClass();
        in.swiggy.address.formV2.analytics.b bVar2 = mVar.f27868i;
        bVar2.getClass();
        in.swiggy.address.formV2.analytics.b.i(bVar2, "click-vn-button", voiceRecordingAction.name(), null, 12);
    }
}
