package com.kessi.photopipcollagemaker;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.bumptech.glide.Glide;
import com.kessi.photopipcollagemaker.Activities.AddTextItemActivity;
import com.kessi.photopipcollagemaker.utils.AdManager;
import com.kessi.photopipcollagemaker.utils.Utils;

import java.io.File;

public class ShareActivity extends AppCompatActivity implements View.OnClickListener {

    ImageView myImg, btnShare, btnDelete, btnBack;
    File file;
    String path;
    boolean isCreation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_share);

        myImg = findViewById(R.id.myImg);
        isCreation = getIntent().getExtras().getBoolean("isCreation");
        path = getIntent().getExtras().getString("path");
        file = new File(path);

        Glide.with(this).load(Uri.fromFile(file)).into(myImg);

        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(this);
        btnShare = findViewById(R.id.btnShare);
        btnShare.setOnClickListener(this);
        btnDelete = findViewById(R.id.btnDelete);
        btnDelete.setOnClickListener(this);

//        LinearLayout adContainer = findViewById(R.id.banner_container);

        FrameLayout nativeContainer = findViewById(R.id.nativeContainer);

        FrameLayout nativeContainerMAX = findViewById(R.id.nativeContainerMAX);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                getResources().getDisplayMetrics().heightPixels * 750 / 1920);
        nativeContainerMAX.setLayoutParams(params);

        if (!AdManager.isloadFbAd) {
            //admob
            AdManager.initAd(ShareActivity.this);
            AdManager.loadNativeAd(ShareActivity.this, nativeContainer);
            AdManager.loadInterAd(ShareActivity.this);
        } else {
            //MAX + Fb Ads
            AdManager.initMAX(ShareActivity.this);
            AdManager.loadNativeMAX(ShareActivity.this, nativeContainerMAX);
            AdManager.maxInterstital(ShareActivity.this);
        }
    }

    @Override
    public void onBackPressed() {
        if (isCreation) {
            super.onBackPressed();
        } else {
            Utils.gotoMain(ShareActivity.this);
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnBack:
                onBackPressed();
                break;

            case R.id.btnShare:
                if (!AdManager.isloadFbAd) {
                    AdManager.adCounter++;
                    AdManager.showInterAd(ShareActivity.this, null,0);
                } else {
                    AdManager.adCounter++;
                    AdManager.showMaxInterstitial(ShareActivity.this, null,0);
                }
                Utils.mShare(path, ShareActivity.this);
                break;

            case R.id.btnDelete:
                if (!AdManager.isloadFbAd) {
                    AdManager.adCounter++;
                    AdManager.showInterAd(ShareActivity.this, null,0);
                } else {
                    AdManager.adCounter++;
                    AdManager.showMaxInterstitial(ShareActivity.this, null,0);
                }
                mDelete(file);
                break;
        }
    }


    public void mDelete(final File mFile) {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(ShareActivity.this);
        alertDialog.setTitle("Delete");
        alertDialog.setMessage("Are you Sure, You want to Delete this Image?");
        alertDialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                if (mFile.exists()) {
                    boolean del = mFile.delete();
                    onBackPressed();
                }
            }
        });
        alertDialog.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        alertDialog.show();
    }

}