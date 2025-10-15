import { Injectable } from '@angular/core';
import serverurl from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
@Injectable({
  providedIn: 'root'
})
export class EducationqualificationService {

  constructor(private http:HttpClient) { }

  getalluser():Observable<EducationqualificationService[]>
  {
    return this.http.get<EducationqualificationService[]>(serverurl+"/educationqualification")
  }
  addem(ad:EducationqualificationService):Observable<EducationqualificationService>
  {
    return this.http.post<EducationqualificationService>(serverurl+"/educationqualification",ad)
  }
  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/educationqualification/"+id)
  }
  update(id:any,ad:EducationqualificationService):Observable<EducationqualificationService>
  {
    return this.http.put<EducationqualificationService>(serverurl+"/educationqualification/"+id,ad)
  }
  search(id:any):Observable<EducationqualificationService>
  {
    return this.http.get<EducationqualificationService>(serverurl+"/educationqualification/"+id)
  }
}
