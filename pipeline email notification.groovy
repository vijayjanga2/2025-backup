#!/usr/bin/groovy
// START (DO NOT CHANGE)
library "shp-sharedlib"
env.SHP_PIPELINE_JENKINS_FILE_NAME = "e2eDeployment"
env.SHP_PIPELINE_JENKINS_FILE_VERSION = "2.0.0"
//END
try {
    node {...
    }
    stage('Approval:Promote to Nexus & Doris Release') {
        //nexusDorisRelease.awaituserInput()    
        }
currentBuild.result = 'SUCCESS'
}// end of the block
catch (Exception err) {
    echo 'This will run only if failed'
if (currentBuild.rawBuild.getActions(jenkins.model.InterruptedBuildAction.class).isEmpty()) {
    currentBuild.result = 'FAILURE'
}
else {
        currentBuild.result = 'ABORTED'
}
}
finally {
    echo "Email enbled is : ${params.SEND_EMAIL}"
    color = (currentBuild.result == "SUCCESS") ? "MediumSeaGreen" : "Tomato"
    isLogAttachEnbled = (currentBuild.result == "SUCCESS") ? false : true
    fullDisplayName = "${currentBuild.fullDisplayName}"
    result = "${currentBuild.result}"
    buildUrl = "${env.BUILD.URL}"
    buildNumber = "${currentBuild.number}"
    if ("${params.SEND_EMAIL}" == "true" ) {
    htmlBodyHead = '''<!DOCTYPE html><html><head><meta name="viewport" content="width=evice-width, initial-scale=1"></head>'''
    htmlBody = '''<body><div class="card" style="width: 100%;border: 2px solid ''' + color +''';"><div class="status" style="background-color: ''' + color + ''';text-alien: center;color: white;"><h1<''' + result + '''</h1></div><div class="container" style="padding: 2px 16px;"><h4>&nbsp;&nbsp;&nbsp;&nbsp;&nbspPipeline Details: ''' +fullDisplayName + ''' </h4><h4>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Build Number: ''' + buildNumber + '''</h4><h4>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp<a href="''' + buildUrl + '''"style="background-color: white;color: black;border: 2px solid ''' + color + ''';padding: 10px 20px;text-align: center;text-docoration: none;display: inline-block;">Click Here to See The Full Log</a></h4></div><br/></div></body></html>'''
    emailext attachLog: isLogAttachEnbled,
    body: htmlBodyHead + htmlBody,
    subject: "Build Status : ${currentBuild.result} || Pipeline Details: ${currentBuild.fullDisplayName}",
    mimeType: 'text/html',
    to: "${params.Email_Recepients}"
    } else {
    echo "No mail will be sent"
    }
} // end of finally block