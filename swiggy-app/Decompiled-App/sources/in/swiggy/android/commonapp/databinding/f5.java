package in.swiggy.android.commonapp.databinding;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsDetailAnalyticsData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class f5 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31321a;
    public in.swiggy.android.mvvm.viewmodels.address.k b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        switch (this.f31321a) {
            case 0:
                this.b.X3();
                break;
            case 1:
                this.b.R3();
                break;
            case 2:
                in.swiggy.android.mvvm.viewmodels.address.k kVar = this.b;
                String str2 = kVar.n;
                VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVar.s;
                String str3 = kVar.f58057g;
                String str4 = !kVar.P ? "downloaded" : "recorded";
                if (str3.equals("directions-to-reach-popup")) {
                    str = "cart-half-card";
                } else {
                    str = str3.equals("track_screen_popup") ? "track-half-card" : str3;
                }
                voiceDirectionsDetailAnalyticsData.getClass();
                voiceDirectionsDetailAnalyticsData.typeOfDelete = str4;
                voiceDirectionsDetailAnalyticsData.typeOfPlayback = null;
                voiceDirectionsDetailAnalyticsData.recordingDuration = null;
                voiceDirectionsDetailAnalyticsData.durationAtPause = null;
                voiceDirectionsDetailAnalyticsData.playBackStage = null;
                voiceDirectionsDetailAnalyticsData.playbackStageDuration = null;
                voiceDirectionsDetailAnalyticsData.playBackErrorReason = null;
                voiceDirectionsDetailAnalyticsData.textNoteUpdateFlag = null;
                voiceDirectionsDetailAnalyticsData.modeOfComplete = null;
                voiceDirectionsDetailAnalyticsData.micPermissionEnabled = null;
                voiceDirectionsDetailAnalyticsData.voiceRecordingStarted = null;
                voiceDirectionsDetailAnalyticsData.recordingErrorReason = null;
                voiceDirectionsDetailAnalyticsData.voiceNoteDuration = null;
                voiceDirectionsDetailAnalyticsData.voiceNoteCreateSource = null;
                voiceDirectionsDetailAnalyticsData.voiceNoteUpdateFlag = null;
                voiceDirectionsDetailAnalyticsData.textNoteCreateSource = null;
                voiceDirectionsDetailAnalyticsData.landing_source = str;
                in.swiggy.android.analytics.interfaces.a aVarT3 = kVar.T3();
                str2.getClass();
                kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                rVar.getClass();
                in.swiggy.android.utils.c.e(str3, "Delete voice instruction", rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData), str2, aVarT3);
                in.swiggy.android.mvvm.viewmodels.address.i iVar = new in.swiggy.android.mvvm.viewmodels.address.i(kVar, 3);
                in.swiggy.android.mvvm.viewmodels.address.i iVar2 = new in.swiggy.android.mvvm.viewmodels.address.i(kVar, 4);
                in.swiggy.android.controllerservices.impl.b bVarV3 = kVar.V3();
                BusinessLine businessLine = kVar.o;
                businessLine.getClass();
                FragmentActivity fragmentActivity = bVarV3.f39082a;
                if (((DeleteVDConfirmationDialogFragment) fragmentActivity.getSupportFragmentManager().findFragmentByTag("DeleteVDConfirmationDialogFragment")) == null) {
                    DeleteVDConfirmationDialogFragment deleteVDConfirmationDialogFragment = new DeleteVDConfirmationDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("extra_business_line", businessLine);
                    deleteVDConfirmationDialogFragment.setArguments(bundle);
                    Context applicationContext = fragmentActivity.getApplicationContext();
                    applicationContext.getClass();
                    in.swiggy.android.dagger.w1 w1Var = (in.swiggy.android.dagger.w1) ((in.swiggy.android.mvvm.e) ((CommonAppApplication) applicationContext).k().get()).f57536a;
                    deleteVDConfirmationDialogFragment.N = (dagger.android.c) w1Var.o5.get();
                    deleteVDConfirmationDialogFragment.P = w1Var.Z7;
                    deleteVDConfirmationDialogFragment.p0 = iVar;
                    deleteVDConfirmationDialogFragment.A0 = iVar2;
                    androidx.fragment.app.q1 q1VarBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.g(0, deleteVDConfirmationDialogFragment, "DeleteVDConfirmationDialogFragment", 1);
                    q1VarBeginTransaction.f();
                    fragmentActivity.getSupportFragmentManager().executePendingTransactions();
                }
                in.swiggy.android.analytics.interfaces.a aVarT4 = kVar.T3();
                String strD = rVar.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData);
                aVarT4.p(str2.equals("dash") ? aVarT4.i("nudge-delete-voice-instruction", "Frictional Nudge - Voice direction delete", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "dash")) : aVarT4.i("nudge-delete-voice-instruction", "Frictional Nudge - Voice direction delete", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "food")));
                break;
            case 3:
                this.b.Y3();
                break;
            case 4:
                this.b.c4();
                break;
            default:
                this.b.R3();
                break;
        }
        return null;
    }
}
