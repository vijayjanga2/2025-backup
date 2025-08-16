pipeline 
{
    agent any
    stages
    {
    

        stage ('Build summary') 
        {
            steps{
                    script{
                        jobNameList = []
                        ROOT_FOLDER_NAME = "${params.ROOT_FOLDER_NAME}"
                        JOB_URL = "https://samplejenkinsurl/"
                        htmlbody = ''
                        htmlHead = '<!DOCTYPE html><html><head><style>table {font-family: arial, sans-serif;border-collapse: collapse;width: 100%;}td,th{border: 1px solid #dddddd;text-align: left;padding: 8px;}tr:nth-child(even) {background-color: #dddddd;}</style></head>'
                        htmlBodyTableData = ''
                        htmlBodyTableHeader = '<font size="2" face=Courier New"><table border="2" style="font-size: 10px;"><tr><th bgcolor="#D2D2CF">Root Folder Name</th><th bgcolor="#D2D2CF">JoB Name</th><th bgcolor="#D2D2CF">Total Build</th><th bgcolor="#ACD1AF">Last successful Build</th><th bgcolor="#F47174">Last Unsuccessful Build</th>Queue Build List</th><th bgcolor="#ACD1AF">Last Successful Build Date</th></th> bgcolor="#F47174">Last Unsuccessful Build</th><th bgcolor="#F47174">Last Unsuccessful Build Date</th><th bgcolor="#D2D2CF">Queue Build List</th><th bgcolor="#D2D2CF">URL</th><th>'
                        htmlHeadEnd = '</table></font></body></html>'
                        Jenkins.instance.getAllItems(AbstractItem.class).each
                        {
                            className = itclass.toString()
                            jobName = it.FullName.toString()
                            if (className != "class com.cloudbees.hudson.plugins.folder.folder" && jobName.contains (ROOT_FOLDER_NAME))
                            {
                                jobNameList.add(jobName)
                            }
                        }
                        println jobNameList
                        for (eachJob in jobNameList)
                        {
                            def job_data = Jenkins.instance.getItemByFullName(eachJob)
                            lastBuild = (job_data.getLastBuild() == null ? '' : job_data.getLastBuild().getNumber().toString()
                            lastSuccessfulBuild = (job_data.getLastSuccessfulBuild() == null) ? '' : job_data.getLastSuccessfulBuild().getNumber().toString()
                            lastSuccessfulBuildDate = (job_data.getLastSuccessfulBuild() == null) ? '' : job_data.getLastSuccessfulBuild() .getTime() .format("dd/MMM").toString()
                            lastUnSuccessfulBuild   = (job_data.getLastUnSuccessfulBuild() == null) ? '' : job_data.getLastUnSuccessfulBuild().getNumber().toString()
                            lastUnSuccessfulBuildDate = (job_data.getLastUnSuccessfulBuild() == null) ? '' : job_data.getLastUnSuccessfulBuild().getTime().format("dd/MMM").toString()
                            queueItems = (job_data.getQueueItem() == null) ? '' : job_data.getQueueItem().getNumber().toString()
                            url = (job_data.getUrl() == null) ? '' : JOB_URL.toString() + job_data.getUrl().toString()
                            htmlBodyTableData = htmlBodyTableData + '<tr>' + '<td>' + ROOT_FOLDER_NAME +'</td>' + '<td>'+ eachJob +'</td>' + '<td>' + lastBuild + '</td>' +'<td>' + lastSuccessfulBuild +'</td>' +'<td>'+ lastSuccessfulBuildDate + '</td>' + '<td>' + lastUnSuccessfulBuild + '</td>' + '<td>'+ lastUnSuccessfulBuildDate +'</td>' + '<td>' + queueItems +'</td>' +'<td><a href="'+ url +'"'>Click Here</a></td>' + '</tr>'
                        } 
                        htmlBody = htmlHead + htmlBodyTableHeader + htmlBodyTableData + htmlHeadEnd
                        println htmlBody
                        writeFile file: Jenkins_Job_Summary_Report.html', text: htmlBody
                        emailext body: ''' Hi Team, <br/><br/>Please find below Build Summary Report of the pipelines.<br/><br/>''' + htmlBody + '''<br/>Thanks,<br/>Devops Team<br/><br/> this is system generated mail''',
                                subject: "Build Summary Report for Life_API",
                                mimeType: 'text/html',
                                to: "${params.Email_Recepients}" 
                }                
            }
        }
    }
 
}         